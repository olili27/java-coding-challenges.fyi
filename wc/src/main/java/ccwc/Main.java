package ccwc;

import java.io.InputStream;
import java.io.PrintStream;

/**
 * Entry point. Wires the pieces together (see the data flow in README.md):
 *
 *   args -> ArgsParser -> Options -> open input -> Counter -> Counts -> Formatter -> stdout
 *
 * All the real logic lives in run(), which takes its streams as parameters
 * instead of using System.in/out/err directly. That way tests can call it with
 * fake streams and check the output and exit code, without starting a new JVM
 * or calling System.exit().
 */
public class Main {

    public static void main(String[] args) {
        int exitCode = run(args, System.in, System.out, System.err);
        System.exit(exitCode);
    }

    /**
     * @return the exit code: 0 on success, 1 on any error
     */
    static int run(String[] args, InputStream stdin, PrintStream out, PrintStream err) {
        // TODO step 6
        //  1. Parse args with ArgsParser.
        //  2. Open the input: the file (Files.newInputStream) or stdin.
        //     - Missing file -> CcwcException("<name>: No such file or directory")  (B9)
        //     - Directory    -> CcwcException("<name>: Is a directory")             (B10)
        //       (Files.exists / Files.isDirectory, or catch the right IOException.)
        //  3. Count with Counter. Close the file when done (try-with-resources),
        //     but don't close stdin; you didn't open it.
        //  4. out.println(formatter.format(counts, options)); return 0.
        //  On CcwcException: err.println("ccwc: " + e.getMessage()); return 1.
        //  Errors go to err only, never out (B11).
        throw new UnsupportedOperationException("TODO: Main.run");
    }
}
