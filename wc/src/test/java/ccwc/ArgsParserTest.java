package ccwc;

import java.util.EnumSet;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Step 5. Requirements B1, B2, B3, B5. */
@DisplayName("Step 5: ArgsParser")
class ArgsParserTest {

    private final ArgsParser parser = new ArgsParser();

    @Test
    void singleFlagAndFile() throws CcwcException {
        Options options = parser.parse(new String[] {"-c", "test.txt"});
        assertEquals(EnumSet.of(Flag.BYTES), options.flags());
        assertEquals("test.txt", options.fileName());
    }

    @Test
    void eachFlagMapsToItsCount() throws CcwcException {
        assertEquals(EnumSet.of(Flag.LINES), parser.parse(new String[] {"-l"}).flags());
        assertEquals(EnumSet.of(Flag.WORDS), parser.parse(new String[] {"-w"}).flags());
        assertEquals(EnumSet.of(Flag.CHARS), parser.parse(new String[] {"-m"}).flags());
        assertEquals(EnumSet.of(Flag.BYTES), parser.parse(new String[] {"-c"}).flags());
    }

    @Test
    @DisplayName("B2: no flags means lines, words, bytes")
    void defaultFlags() throws CcwcException {
        Options options = parser.parse(new String[] {"test.txt"});
        assertEquals(EnumSet.of(Flag.LINES, Flag.WORDS, Flag.BYTES), options.flags());
    }

    @Test
    @DisplayName("B7: no file name means stdin")
    void noFileMeansStdin() throws CcwcException {
        Options options = parser.parse(new String[] {"-l"});
        assertNull(options.fileName());
        assertTrue(options.readsStdin());
    }

    @Test
    void noArgsAtAll() throws CcwcException {
        Options options = parser.parse(new String[] {});
        assertEquals(EnumSet.of(Flag.LINES, Flag.WORDS, Flag.BYTES), options.flags());
        assertNull(options.fileName());
    }

    @Test
    @DisplayName("B3: separate flags")
    void separateFlags() throws CcwcException {
        Options options = parser.parse(new String[] {"-w", "-l", "f"});
        assertEquals(EnumSet.of(Flag.LINES, Flag.WORDS), options.flags());
        assertEquals("f", options.fileName());
    }

    @Test
    @DisplayName("B3: combined flags")
    void combinedFlags() throws CcwcException {
        Options options = parser.parse(new String[] {"-lw", "f"});
        assertEquals(EnumSet.of(Flag.LINES, Flag.WORDS), options.flags());
    }

    @Test
    @DisplayName("B5: unknown flag")
    void unknownFlag() {
        CcwcException e = assertThrows(CcwcException.class,
                () -> parser.parse(new String[] {"-z", "f"}));
        assertEquals("invalid option -- 'z'", e.getMessage());
    }

    @Test
    @DisplayName("B5: unknown flag inside a combined group")
    void unknownFlagInGroup() {
        CcwcException e = assertThrows(CcwcException.class,
                () -> parser.parse(new String[] {"-lzw"}));
        assertEquals("invalid option -- 'z'", e.getMessage());
    }

    @Test
    void noFlagArgsPassedWithFilenameContainingHyphen() throws CcwcException{
        Options options = parser.parse(new String[] {"hello-world.txt"});
        assertEquals(EnumSet.of(Flag.LINES, Flag.WORDS, Flag.BYTES), options.flags());
        assertFalse(options.readsStdin());
        assertEquals("hello-world.txt", options.fileName());
    }

    @Test
    void flagArgsPassedWithFilenameContainingHyphen () throws CcwcException {
        Options options = parser.parse(new String[] {"-l", "-c", "hello-world.txt"});
        assertEquals(EnumSet.of(Flag.LINES, Flag.BYTES), options.flags());
        assertFalse(options.readsStdin());
        assertEquals("hello-world.txt", options.fileName());
    }
}
