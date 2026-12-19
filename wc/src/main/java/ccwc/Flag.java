package ccwc;

import java.util.Optional;

/**
 * The things ccwc can count.
 *
 * The declaration order IS the output order (B4): lines, words, chars, bytes.
 * An EnumSet always iterates in declaration order, whatever order the user
 * typed the flags in.
 */
public enum Flag {
    LINES('l'),  // -l
    WORDS('w'),  // -w
    CHARS('m'),  // -m
    BYTES('c');   // -c

    private final char letter;

    Flag(char letter) {
        this.letter = letter;
    }

    public char letter() {
        return  letter;
    }

    public static Optional<Flag> fromLetter(char letter) {
        for(Flag flag: values()) {
            if(flag.letter == letter) {
                return  Optional.of(flag);
            }
        }

        return Optional.empty();
    }
}
