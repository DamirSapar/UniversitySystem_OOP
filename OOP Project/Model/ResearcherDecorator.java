
import java.io.*;
import java.util.*;

/**
 * 
 */
public abstract class ResearcherDecorator extends UserDecorator {

    /**
     * Default constructor
     */
    public ResearcherDecorator() {
    }

    /**
     * 
     */
    public void hIndex;

    /**
     * 
     */
    public void papers: List<ResearchPaper>;

    /**
     * 
     */
    public void projects: List<ResearchProject>;



    /**
     * @param c
     */
    public void printPapers(Comparator c) {
        // TODO implement here
    }

    /**
     * 
     */
    public void calculateHIndex() {
        // TODO implement here
    }

}