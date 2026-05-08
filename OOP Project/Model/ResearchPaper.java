import java.util.*;
import java.io.Serializable;

public class ResearchPaper implements Serializable {

    private String title;
    private List<String> authors;
    private int citations;
    private String journal;
    private int pages;
    private Date date;
    private String doi;
    private File file;

    public ResearchPaper() {
        this.authors = new ArrayList<>();
    }

    public ResearchPaper(String title, List<String> authors, int citations,
                         String journal, int pages, Date date, String doi) {
        this.title = title;
        this.authors = authors != null ? authors : new ArrayList<>();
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

    public void addAuthor(String author) {
        this.authors.add(author);
    }

    @Override
    public String toString() {
        return String.format("ResearchPaper[Title: %s, Authors: %s, Citations: %d, Journal: %s, Pages: %d, DOI: %s]",
                title, authors, citations, journal, pages, doi);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ResearchPaper that = (ResearchPaper) o;
        return Objects.equals(doi, that.doi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(doi);
    }
}
