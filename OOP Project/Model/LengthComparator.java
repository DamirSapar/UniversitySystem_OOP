
import java.io.*;
import java.util.*;

/**
 * 
 */
public class LengthComparator implements Comparator {

    /**
     * Default constructor
     */
    public LengthComparator() {
    }

    /**
     * @param o1
     * @param o2
     * @return negative if o1 is shorter, 0 if equal, positive if o1 is longer
     */
    public int compare(Object o1, Object o2) {
        ResearchPaper p1 = (ResearchPaper) o1;
        ResearchPaper p2 = (ResearchPaper) o2;
        return Integer.compare(p1.getPages(), p2.getPages()); // shortest first
    }

}
