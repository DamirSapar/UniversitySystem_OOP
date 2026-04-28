import java.util.*;
import java.io.Serializable;

public class ResearchPaper implements Serializable {
    // В ТЗ сказано: "ResearchPaper: title, authors, citations, journal, pages, date, doi"
    
    private String title;
    private List<String> authors; // Авторов может быть несколько
    private int citations;
    private String journal;
    private int pages;
    private Date date;
    private String doi;
    private File file; // Ссылка на сам файл статьи

    public ResearchPaper() {
        this.authors = new ArrayList<>();
    }

}