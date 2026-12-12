package ccwc;

/**
 * The things ccwc can count.
 *
 * The declaration order IS the output order (B4): lines, words, chars, bytes.
 * An EnumSet always iterates in declaration order, whatever order the user
 * typed the flags in.
 */
public enum Flag {
    LINES,  // -l
    WORDS,  // -w
    CHARS,  // -m
    BYTES   // -c
}
