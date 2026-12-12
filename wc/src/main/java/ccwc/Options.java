package ccwc;

import java.util.Set;

/**
 * What the user asked for: which counts to print, and where to read from.
 *
 * @param flags    the counts to print (never empty; defaults already applied)
 * @param fileName the file to read, or null to read stdin
 */
public record Options(Set<Flag> flags, String fileName) {

    public boolean readsStdin() {
        return fileName == null;
    }
}
