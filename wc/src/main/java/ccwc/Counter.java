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

    private static boolean isWhitespace(int characterValue) {
//        return (characterValue == 32) || (characterValue == 9) || (characterValue == 10) || (characterValue == 11 ) || (characterValue == 12) || (characterValue == 13);
        return characterValue == ' ' || (characterValue >= '\t' && characterValue <= '\r');   // space, or 9..13 (\t \n \v \f \r)
    }

    public Counts count(InputStream in) throws IOException {
        long lines = 0;
        long words = 0;
        long chars = 0;
        long bytes = 0;
        boolean inWord = false;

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

        byte[] chunk = new byte[BUFFER_SIZE];

        int numberOfBytes;
        while((numberOfBytes = in.read(chunk)) != -1) {
            for(int byteCount = 0; byteCount < numberOfBytes; byteCount++) {
                int byteItem = chunk[byteCount];

                bytes++;

                if(byteItem == '\n') { // 10
                    lines++;
                }

                if((byteItem & 0b11000000) != 0b10000000) {
                    chars++;
                }

                if(isWhitespace((byteItem))) {
                    inWord = false;
                } else if (!inWord) {
                    words++;
                    inWord = true;
                }
            }
        }

         return new Counts(lines, words, chars, bytes);
    }
}
