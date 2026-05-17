package utils;

import java.io.*;
import java.util.*;

/**
 * 
 */
import java.util.Date;

import research.ResearchPaper;

public class DateComparator implements Comparator {
    private static final long serialVersionUID = 1L;

    @Override
    public int compare(Object o1, Object o2) {
        ResearchPaper p1 = (ResearchPaper) o1;
        ResearchPaper p2 = (ResearchPaper) o2;
        Date d1 = p1.getPublicationDate();
        Date d2 = p2.getPublicationDate();
        if (d1 == null && d2 == null) return 0;
        if (d1 == null) return 1;
        if (d2 == null) return -1;
        return d2.compareTo(d1);
    }
}
