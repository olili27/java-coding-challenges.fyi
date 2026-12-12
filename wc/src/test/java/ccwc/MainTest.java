package ccwc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Step 6: end-to-end through Main.run(), with fake stdin/stdout/stderr.
 * Covers F4-F7 and the acceptance tests (req.txt section 4).
 *
 * Maven runs tests from the project folder, so "test.txt" is found there.
 */
@DisplayName("Step 6: Main (end to end)")
class MainTest {

    /** What one run produced. */
    record Result(int exitCode, String out, String err) {}

    private static Result ccwcWithStdin(String stdin, String... args) {
        InputStream in = new ByteArrayInputStream(stdin.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ByteArrayOutputStream err = new ByteArrayOutputStream();
        int code = Main.run(args,
                in,
                new PrintStream(out, true, StandardCharsets.UTF_8),
                new PrintStream(err, true, StandardCharsets.UTF_8));
        return new Result(code, out.toString(StandardCharsets.UTF_8), err.toString(StandardCharsets.UTF_8));
    }

    private static Result ccwc(String... args) {
        return ccwcWithStdin("", args);
    }

    private static String line(String s) {
        return s + System.lineSeparator();
    }

    private static void assertSuccess(String expectedLine, Result r) {
        assertEquals("", r.err(), "stderr");
        assertEquals(line(expectedLine), r.out(), "stdout");
        assertEquals(0, r.exitCode(), "exit code");
    }

    private static void assertError(String expectedErr, Result r) {
        assertEquals("", r.out(), "stdout must be empty on error (B11)");
        assertEquals(line(expectedErr), r.err(), "stderr");
        assertEquals(1, r.exitCode(), "exit code");
    }

    // ---- Acceptance tests: test.txt (req.txt section 4) ----

    @Test
    void bytes() {
        assertSuccess("342190 test.txt", ccwc("-c", "test.txt"));
    }

    @Test
    void lines() {
        assertSuccess("7145 test.txt", ccwc("-l", "test.txt"));
    }

    @Test
    void words() {
        assertSuccess("58164 test.txt", ccwc("-w", "test.txt"));
    }

    @Test
    void chars() {
        assertSuccess("339292 test.txt", ccwc("-m", "test.txt"));
    }

    @Test
    void defaultOutput() {
        assertSuccess("  7145  58164 342190 test.txt", ccwc("test.txt"));
    }

    @Test
    void stdinLines() throws IOException {
        String content = Files.readString(Path.of("test.txt"));
        assertSuccess("7145", ccwcWithStdin(content, "-l"));
    }

    @Test
    void stdinDefault() throws IOException {
        String content = Files.readString(Path.of("test.txt"));
        assertSuccess("  7145  58164 342190", ccwcWithStdin(content));
    }

    // ---- F4-F7 ----

    @Test
    @DisplayName("F4: empty stdin")
    void emptyStdin() {
        assertSuccess("0 0 0", ccwcWithStdin(""));
    }

    @Test
    @DisplayName("F5: unknown flag")
    void unknownFlag() {
        assertError("ccwc: invalid option -- 'z'", ccwc("-z", "test.txt"));
    }

    @Test
    @DisplayName("F6: missing file")
    void missingFile() {
        assertError("ccwc: nope.txt: No such file or directory", ccwc("nope.txt"));
    }

    @Test
    @DisplayName("F7: directory")
    void directory(@TempDir Path dir) {
        String name = dir.toString();
        assertError("ccwc: " + name + ": Is a directory", ccwc(name));
    }

    @Test
    @DisplayName("E1: empty file")
    void emptyFile(@TempDir Path dir) throws IOException {
        Path empty = Files.createFile(dir.resolve("empty.txt"));
        assertSuccess("0 0 0 " + empty, ccwc(empty.toString()));
    }
}
