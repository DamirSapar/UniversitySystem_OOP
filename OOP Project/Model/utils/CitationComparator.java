package utils;

import java.io.*;
import java.util.*;

import research.ResearchPaper;

/**
 * Compares ResearchPapers by number of citations (descending).
 */
public class CitationComparator implements Comparator {
    private static final long serialVersionUID = 1L;

    @Override
    public int compare(Object o1, Object o2) {
        ResearchPaper p1 = (ResearchPaper) o1;
        ResearchPaper p2 = (ResearchPaper) o2;
        return Integer.compare(p2.getCitations(), p1.getCitations());
    }
}
