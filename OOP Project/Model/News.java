import java.io.Serializable;
import java.util.Date;

public class News implements Serializable {
    private String title;
    private String content;
    private Date date;
    private NewsTopic topic;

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
