import java.io.*;
import java.util.*;

public abstract class ResearcherDecorator extends UserDecorator {

    public int hIndex;
    public List<ResearchPaper> papers;
    public List<ResearchProject> projects;

    public ResearcherDecorator() {
        this.papers = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    public ResearcherDecorator(User decoratedUser) {
        super(decoratedUser);
        this.papers = new ArrayList<>();
        this.projects = new ArrayList<>();
    }

    /**
     * Sorts and prints papers using the given comparator
     */
    public void printPapers(Comparator c) {
        List<ResearchPaper> sorted = new ArrayList<>(papers);
        sorted.sort((o1, o2) -> c.compare(o1, o2));
        for (ResearchPaper paper : sorted) {
            System.out.println(paper);
        }
    }

    /**
     * Calculates the H-index based on citation counts.
     * H-index = largest h such that h papers have at least h citations.
     */
    public void calculateHIndex() {
        List<Integer> citations = new ArrayList<>();
        for (ResearchPaper paper : papers) {
            citations.add(paper.getCitations());
        }
        citations.sort(Collections.reverseOrder());

        int h = 0;
        for (int i = 0; i < citations.size(); i++) {
            if (citations.get(i) >= i + 1) {
                h = i + 1;
            } else {
                break;
            }
        }
        this.hIndex = h;
        System.out.println("H-index: " + h);
    }
}
