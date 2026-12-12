package ccwc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.EnumSet;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Step 5. Requirements B4, B6, B7, B8, N3. */
@DisplayName("Step 5: Formatter")
class FormatterTest {

    private final Formatter formatter = new Formatter();

    @Test
    void singleCountWithFile() {
        Options options = new Options(EnumSet.of(Flag.BYTES), "test.txt");
        Counts counts = new Counts(7145, 58164, 339292, 342190);
        assertEquals("342190 test.txt", formatter.format(counts, options));
    }

    @Test
    @DisplayName("B7: stdin prints no file name")
    void stdinHasNoFileName() {
        Options options = new Options(EnumSet.of(Flag.WORDS), null);
        assertEquals("2", formatter.format(new Counts(1, 2, 7, 7), options));
    }

    @Test
    @DisplayName("B4: fixed order lines, words, chars, bytes")
    void fixedOrder() {
        Options options = new Options(EnumSet.of(Flag.BYTES, Flag.CHARS), "f");
        assertEquals("6 7 f", formatter.format(new Counts(1, 1, 6, 7), options));
    }

    @Test
    @DisplayName("N3: right-aligned to the widest number")
    void rightAligned() {
        Options options = new Options(EnumSet.of(Flag.LINES, Flag.WORDS, Flag.BYTES), "f");
        assertEquals("  3  12 100 f", formatter.format(new Counts(3, 12, 0, 100), options));
    }

    @Test
    void defaultOutputForTestFile() {
        Options options = new Options(EnumSet.of(Flag.LINES, Flag.WORDS, Flag.BYTES), "test.txt");
        Counts counts = new Counts(7145, 58164, 339292, 342190);
        assertEquals("  7145  58164 342190 test.txt", formatter.format(counts, options));
    }

    @Test
    void allZeros() {
        Options options = new Options(EnumSet.of(Flag.LINES, Flag.WORDS, Flag.BYTES), null);
        assertEquals("0 0 0", formatter.format(new Counts(0, 0, 0, 0), options));
    }
}
