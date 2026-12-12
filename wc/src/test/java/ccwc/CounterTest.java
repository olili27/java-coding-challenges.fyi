package ccwc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Examples E1-E9 from req.txt, section 3.
 *
 * Each nested class is one step. Run one step at a time, e.g.:
 *   mvn test -Dtest='CounterTest$Step1Bytes'
 */
class CounterTest {

    /** id, input, lines, words, chars, bytes */
    static Stream<Arguments> examples() {
        return Stream.of(
                Arguments.of("E1 empty",           "",               0, 0, 0, 0),
                Arguments.of("E2 basic",           "hello\n",        1, 1, 6, 6),
                Arguments.of("E3 no final \\n",    "one two",        0, 2, 7, 7),
                Arguments.of("E4 three lines",     "a\nb\nc\n",      3, 3, 6, 6),
                Arguments.of("E5 blanks only",     "  \t\n\n ",      2, 0, 6, 6),
                Arguments.of("E6 runs of blanks",  "a   b\t\tc\n",   1, 3, 9, 9),
                Arguments.of("E7 multibyte",       "héllo\n",        1, 1, 6, 7),
                Arguments.of("E8 CRLF",            "a\r\nb\r\n",     2, 2, 6, 6),
                Arguments.of("E9 blank lines",     "\n\n\n",         3, 0, 3, 3)
        );
    }

    private static Counts count(String input) throws IOException {
        byte[] bytes = input.getBytes(StandardCharsets.UTF_8);
        return new Counter().count(new ByteArrayInputStream(bytes));
    }

    @Nested
    @DisplayName("Step 1: bytes (-c)")
    class Step1Bytes {
        @ParameterizedTest(name = "{0}")
        @MethodSource("ccwc.CounterTest#examples")
        void countsBytes(String id, String input, long lines, long words, long chars, long bytes)
                throws IOException {
            assertEquals(bytes, count(input).bytes());
        }
    }

    @Nested
    @DisplayName("Step 2: lines (-l)")
    class Step2Lines {
        @ParameterizedTest(name = "{0}")
        @MethodSource("ccwc.CounterTest#examples")
        void countsLines(String id, String input, long lines, long words, long chars, long bytes)
                throws IOException {
            assertEquals(lines, count(input).lines());
        }
    }

    @Nested
    @DisplayName("Step 3: words (-w)")
    class Step3Words {
        @ParameterizedTest(name = "{0}")
        @MethodSource("ccwc.CounterTest#examples")
        void countsWords(String id, String input, long lines, long words, long chars, long bytes)
                throws IOException {
            assertEquals(words, count(input).words());
        }
    }

    @Nested
    @DisplayName("Step 4: characters (-m)")
    class Step4Chars {
        @ParameterizedTest(name = "{0}")
        @MethodSource("ccwc.CounterTest#examples")
        void countsChars(String id, String input, long lines, long words, long chars, long bytes)
                throws IOException {
            assertEquals(chars, count(input).chars());
        }
    }
}
