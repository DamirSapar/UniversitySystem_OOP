
import java.io.*;
import java.util.*;

/**
 * 
 */
public class DateComparator implements Comparator {

    /**
     * Default constructor
     */
    public DateComparator() {
    }

    /**
     * @param o1
     * @param o2
     * @return negative if o1 is earlier, 0 if equal, positive if o1 is later
     */
    public int compare(Object o1, Object o2) {
        ResearchPaper p1 = (ResearchPaper) o1;
        ResearchPaper p2 = (ResearchPaper) o2;
        return p2.getPublicationDate().compareTo(p1.getPublicationDate()); // newest first
    }

}
