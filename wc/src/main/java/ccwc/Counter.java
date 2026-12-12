package ccwc;

import java.io.IOException;
import java.io.InputStream;

/**
 * Reads the input exactly once and computes all four counts.
 * Does not know about flags, files or stdin; it only sees a stream of bytes.
 *
 * Requirements: D1-D4, N1 (single pass), N2 (constant memory) in req.txt.
 * Word counting: see the state machine in README.md.
 */
public class Counter {

    private static final int BUFFER_SIZE = 8192;

    public Counts count(InputStream in) throws IOException {
        long lines = 0;
        long words = 0;
        long chars = 0;
        long bytes = 0;

        // TODO steps 1-4
        //  - Read in chunks: byte[] buffer = new byte[BUFFER_SIZE]; in.read(buffer) ...
        //    Do NOT use readAllBytes() or Files.readAllLines() (N2, and D2 traps).
        //  - For every byte, update the counts:
        //      step 1 bytes: every byte
        //      step 2 lines: '\n'
        //      step 3 words: the two-state machine (boolean inWord)
        //      step 4 chars: how can you tell, byte by byte, where a UTF-8
        //                    character starts? (Look up "UTF-8 continuation byte".)
        //  - Careful: Java's byte is signed. (b & 0xFF) gives you 0..255.

        throw new UnsupportedOperationException("TODO: Counter.count");
        // return new Counts(lines, words, chars, bytes);
    }
}
