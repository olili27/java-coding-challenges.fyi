package ccwc;

/**
 * A user-facing error. The message is printed after "ccwc: " on stderr,
 * and the program exits with code 1.
 *
 * Examples of messages (see req.txt B5, B9, B10):
 *   "invalid option -- 'z'"
 *   "nope.txt: No such file or directory"
 *   "somedir: Is a directory"
 */
public class CcwcException extends Exception {

    public CcwcException(String message) {
        super(message);
    }
}
