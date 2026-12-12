package ccwc;

/**
 * The result of reading the input once: all four counts together.
 */
public record Counts(long lines, long words, long chars, long bytes) {

    /** The count for one flag. Handy in the Formatter. */
    public long get(Flag flag) {
        return switch (flag) {
            case LINES -> lines;
            case WORDS -> words;
            case CHARS -> chars;
            case BYTES -> bytes;
        };
    }
}
