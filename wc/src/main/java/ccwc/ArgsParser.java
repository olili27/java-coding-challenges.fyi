package ccwc;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/**
 * Turns the command line into Options. Does not open files or count anything.
 * Requirements: B1, B2, B3, B5 in req.txt.
 */
public class ArgsParser {

    /**
     * @param args e.g. ["-w", "-l", "test.txt"] or ["-lw"] or []
     * @return the flags to print (defaults applied if none given) and the file name (or null)
     * @throws CcwcException for an unknown flag, message: "invalid option -- 'z'"
     */
    public Options parse(String[] args) throws CcwcException {
        // TODO step 5
        //  - An argument starting with '-' holds one or more flags: "-l", "-lw".
        //  - Anything else is the file name.
        //  - No flags given -> LINES, WORDS, BYTES (B2).
        //  - Tip: collect flags in an EnumSet<Flag>.
//        throw new UnsupportedOperationException("TODO: ArgsParser.parse");

        EnumSet<Flag> flagsOptions = EnumSet.noneOf(Flag.class);

        String filenamesPassed = null;

        for(String arg: args) {

            if(arg.startsWith("-")) {
                for(int index = 1; index < arg.length(); index++) {
                    char letter = arg.charAt(index);
                    Flag flag = Flag.fromLetter(letter).orElseThrow(() -> new CcwcException(String.format("invalid option -- '%c'", letter)));
                    flagsOptions.add(flag);
                }
            } else {
                filenamesPassed = arg;
            }
        }

        if(flagsOptions.isEmpty()) {
            flagsOptions = EnumSet.of(Flag.LINES, Flag.WORDS, Flag.BYTES);
        }

        return new Options(flagsOptions, filenamesPassed);
    }
}
