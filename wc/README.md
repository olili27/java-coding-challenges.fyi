# ccwc — Build Your Own wc

My solution to the [Coding Challenges wc challenge](https://codingchallenges.fyi/challenges/challenge-wc):
a clone of the Unix `wc` tool, written in Java.

Requirements: [req.txt](req.txt) (first version: [req-v1.txt](req-v1.txt))

## Usage

```
ccwc [-c] [-l] [-w] [-m] [file]
```

| Flag | Counts     |
|------|------------|
| `-c` | bytes      |
| `-l` | lines      |
| `-w` | words      |
| `-m` | characters |

With no flags, prints lines, words and bytes. With no file, reads stdin.

## Build, test, run

Requires Java 21 and Maven.

```bash
mvn test                                   # run all tests
mvn test -Dtest='CounterTest$Step1Bytes'   # run one step's tests
mvn compile && ./ccwc -l test.txt          # run the tool
```

## Project layout

```
src/main/java/ccwc/
  Main.java          wires everything together; run() is testable, main() just calls it
  ArgsParser.java    String[] args  -> Options
  Options.java       record: which flags, which file (null = stdin)
  Counter.java       InputStream    -> Counts   (single pass)
  Counts.java        record: lines, words, chars, bytes
  Formatter.java     Counts + Options -> output line
  Flag.java          enum; declaration order = output order
  CcwcException.java user-facing error ("ccwc: <message>", exit 1)
src/test/java/ccwc/
  CounterTest.java     steps 1-4  (examples E1-E9)
  ArgsParserTest.java  step 5
  FormatterTest.java   step 5
  MainTest.java        step 6     (F4-F7 + acceptance tests on test.txt)
```

## Design

### 1. Data flow: read the input once

```
 args ──► ArgsParser ──► Options {flags, source}
                              │
          file / stdin ──► InputStream
                              │  (read once, in chunks)
                              ▼
                         Counter ──► Counts {lines, words, chars, bytes}
                              │
                              ▼
                         Formatter ──► stdout     (errors ──► stderr, exit 1)
```

**Key idea:** the `Counter` always computes all four counts in a single pass.
The flags only decide what gets **printed**, not what gets **counted**.
That one decision covers stdin (it can't be read twice), combined flags, and
huge files (constant memory).

### 2. Word counting: a two-state machine

```
                      non-whitespace
                      → words++
             ┌───────────────────────────┐
             │                           ▼
        ┌─────────┐                 ┌─────────┐
  ────► │ OUTSIDE │                 │ INSIDE  │
 start  │ a word  │                 │ a word  │
        └─────────┘                 └─────────┘
          │    ▲  ▲                   │  │  ▲
          │    │  │   whitespace      │  │  │
          └────┘  └───────────────────┘  └──┘
        whitespace                   non-whitespace
         (stay)                          (stay)
```

#### How to read it

- **Boxes are states**: where you are right now. There are only two:
  between words (`OUTSIDE`) or in the middle of one (`INSIDE`).
  In code, a state is just a variable: `boolean inWord`.
- **The arrow marked `start`** shows the starting state. Before reading
  anything, you're not in a word.
- **Every other arrow is a transition**: "if I'm in *this* box and the next
  character is *this kind*, I move to *that* box."
  - The label says what triggers it (`whitespace` / `non-whitespace`).
  - Text after `→` is an action to do while taking that arrow (`words++`).
- **An arrow that loops back to its own box** means "stay where you are".
- Each box has exactly one arrow for each kind of character, so at every step
  you always know where to go next.

The same machine as a table (read a row as "if I'm in this state and see this
character…"):

| Current state | Next character  | New state | Action    |
|---------------|-----------------|-----------|-----------|
| OUTSIDE       | whitespace      | OUTSIDE   | —         |
| OUTSIDE       | non-whitespace  | INSIDE    | `words++` |
| INSIDE        | non-whitespace  | INSIDE    | —         |
| INSIDE        | whitespace      | OUTSIDE   | —         |

**Only one transition counts:** OUTSIDE → INSIDE, the moment a word *starts*.

#### Trace: `" hi  yo"` → 2 words

Follow the diagram with your finger, one character at a time:

| Char  | State before | Kind           | Arrow taken        | State after | words |
|-------|--------------|----------------|--------------------|-------------|-------|
| start | —            | —              | start              | OUTSIDE     | 0     |
| `' '` | OUTSIDE      | whitespace     | loop (stay)        | OUTSIDE     | 0     |
| `h`   | OUTSIDE      | non-whitespace | OUTSIDE → INSIDE   | INSIDE      | **1** |
| `i`   | INSIDE       | non-whitespace | loop (stay)        | INSIDE      | 1     |
| `' '` | INSIDE       | whitespace     | INSIDE → OUTSIDE   | OUTSIDE     | 1     |
| `' '` | OUTSIDE      | whitespace     | loop (stay)        | OUTSIDE     | 1     |
| `y`   | OUTSIDE      | non-whitespace | OUTSIDE → INSIDE   | INSIDE      | **2** |
| `o`   | INSIDE       | non-whitespace | loop (stay)        | INSIDE      | 2     |

Why it works where `split(" ")` breaks:
- Many spaces in a row: they all loop on OUTSIDE, so nothing is counted.
- Leading or trailing spaces: same; only the *start* of a word counts.
- Empty input: you never leave `start`, so words = 0.

Exercise: trace examples E5 (`"  \t\n\n "` → 0) and E6 (`"a   b\t\tc\n"` → 3)
from [req.txt](req.txt) by hand before writing the code.
