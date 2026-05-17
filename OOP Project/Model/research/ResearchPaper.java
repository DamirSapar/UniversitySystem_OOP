package research;
import java.io.Serializable;
import java.util.*;

import management.File;

/**
 * Stores metadata for a research publication following IEEE standards.
 * Includes fields for DOI, citation count, publication date, and journal details.
 * Used for h-index calculations and researcher rankings.
 */

public class ResearchPaper implements Serializable {
    private static final long serialVersionUID = 1L;

    private String title;
    private List<String> authors = new ArrayList<>();
    private int citations;
    private String journal;
    private int pages;
    private Date date;
    private String doi;
    private File file;

    public ResearchPaper() {}

    public ResearchPaper(String title, List<String> authors, int citations, String journal, int pages, Date date, String doi) {
        this.title = title;
        this.authors = authors != null ? authors : new ArrayList<String>();
        this.citations = citations;
        this.journal = journal;
        this.pages = pages;
        this.date = date;
        this.doi = doi;
    }

    public String getTitle() { return title; }
    public List<String> getAuthors() { return authors; }
    public int getCitations() { return citations; }
    public String getJournal() { return journal; }
    public int getPages() { return pages; }
    public Date getPublicationDate() { return date; }
    public String getDoi() { return doi; }
    public File getFile() { return file; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthors(List<String> authors) { this.authors = authors; }
    public void setCitations(int citations) { this.citations = citations; }
    public void setJournal(String journal) { this.journal = journal; }
    public void setPages(int pages) { this.pages = pages; }
    public void setDate(Date date) { this.date = date; }
    public void setDoi(String doi) { this.doi = doi; }
    public void setFile(File file) { this.file = file; }

    public void addAuthor(String author) { if (author != null) authors.add(author); }

    @Override
    public String toString() {
        return String.format("ResearchPaper[title=%s, authors=%s, citations=%d, journal=%s, pages=%d, DOI=%s]", title, authors, citations, journal, pages, doi);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ResearchPaper)) return false;
        ResearchPaper that = (ResearchPaper) o;
        return Objects.equals(doi, that.doi) && Objects.equals(title, that.title);
    }

    @Override
    public int hashCode() { return Objects.hash(title, doi); }
}
