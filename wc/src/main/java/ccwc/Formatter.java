package ccwc;

/**
 * Turns the counts into the output line. Prints only what the flags asked for.
 *
 * Requirements: B4 (fixed order), B6/B7 (file name or not), B8, N3 in req.txt.
 */
public class Formatter {

    /**
     * Rules:
     *  - Print the counts for options.flags(), in Flag declaration order.
     *  - Each number is right-aligned to the width of the WIDEST printed number (N3).
     *  - Values are separated by one space.
     *  - If reading a file, add " " + fileName at the end. Stdin: nothing after the numbers.
     *  - No trailing newline (Main adds it).
     *
     * Examples:
     *   Counts(7145, 58164, 339292, 342190), flags [LINES, WORDS, BYTES], "test.txt"
     *     -> "  7145  58164 342190 test.txt"
     *   Counts(1, 2, 7, 7), flags [WORDS], stdin
     *     -> "2"
     */
    public String format(Counts counts, Options options) {
        // TODO step 5
        //  - Tip: String.format("%" + width + "d", n) right-aligns n to width.
        throw new UnsupportedOperationException("TODO: Formatter.format");
    }
}
