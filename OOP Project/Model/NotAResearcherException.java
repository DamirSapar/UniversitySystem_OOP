
import java.io.*;
import java.util.*;

public class NotAResearcherException extends Exception {

    public NotAResearcherException() {
        super("This user is not a researcher.");
    }

    public NotAResearcherException(String message) {
        super(message);
    }
}
