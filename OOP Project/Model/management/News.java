package management;
import java.io.Serializable;
import java.util.Date;

import utils.NewsTopic;

public class News implements Serializable {
    private static final long serialVersionUID = 1L;

    private String title;
    private String content;
    private Date date;
    private NewsTopic topic;

    public News() { this.date = new Date(); }

    public News(String title, String content, NewsTopic topic) {
        this.title = title;
        this.content = content;
        this.topic = topic;
        this.date = new Date();
    }

    public String getTitle() { return title; }
    public String getContent() { return content; }
    public NewsTopic getTopic() { return topic; }
    public Date getDate() { return date; }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s)\n%s", topic, title, date, content);
    }
}
