package research;
import java.io.*;
import java.util.*;

import users.User;
import utils.Comparator;

/**
 * Implements the Decorator pattern to dynamically add research capabilities to Users.
 * This class allows Students and Teachers to manage research papers and projects.
 * Includes logic for calculating the h-index based on publication citations.
 * @see <a href="https://en.wikipedia.org/wiki/H-index">H-index Definition</a>
 */

public class ResearcherDecorator extends UserDecorator {
    private static final long serialVersionUID = 1L;

    private int hIndex;
    private List<ResearchPaper> papers = new ArrayList<>();
    private List<ResearchProject> projects = new ArrayList<>();

    public ResearcherDecorator() { super(); }

    public ResearcherDecorator(User decoratedUser) {
        super(decoratedUser);
    }

    public void addPaper(ResearchPaper paper) {
        if (paper != null && !papers.contains(paper)) papers.add(paper);
        calculateHIndex();
    }

    public void addProject(ResearchProject project) {
        if (project != null && !projects.contains(project)) projects.add(project);
    }

    public void printPapers(Comparator c) {
        List<ResearchPaper> sorted = new ArrayList<>(papers);
        if (c != null) sorted.sort(new java.util.Comparator<ResearchPaper>() {
            @Override
            public int compare(ResearchPaper o1, ResearchPaper o2) {
                return c.compare(o1, o2);
            }
        });
        for (ResearchPaper paper : sorted) System.out.println(paper);
    }

    public int calculateHIndex() {
        List<Integer> citations = new ArrayList<>();
        for (ResearchPaper paper : papers) citations.add(paper.getCitations());
        Collections.sort(citations, Collections.reverseOrder());
        int h = 0;
        for (int i = 0; i < citations.size(); i++) {
            if (citations.get(i) >= i + 1) h = i + 1;
            else break;
        }
        this.hIndex = h;
        return h;
    }

    public int getTotalCitations() {
        int total = 0;
        for (ResearchPaper p : papers) total += p.getCitations();
        return total;
    }

    public int getCitationsForYear(int year) {
        int total = 0;
        Calendar cal = Calendar.getInstance();
        for (ResearchPaper p : papers) {
            if (p.getPublicationDate() == null) continue;
            cal.setTime(p.getPublicationDate());
            if (cal.get(Calendar.YEAR) == year) total += p.getCitations();
        }
        return total;
    }

    public int getHIndex() { return hIndex; }
    public List<ResearchPaper> getPapers() { return papers; }
    public List<ResearchProject> getProjects() { return projects; }

    @Override
    public String getRoleInfo() {
        return super.getRoleInfo() + " + Researcher, H-index " + hIndex + ", citations " + getTotalCitations();
    }
}
