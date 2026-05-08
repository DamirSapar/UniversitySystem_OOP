import java.io.*;
import java.util.*;

public class ResearchProject {

    private String topic;
    private List<ResearchPaper> publishedPapers;
    private List<User> participants;

    public ResearchProject() {
        this.publishedPapers = new ArrayList<>();
        this.participants = new ArrayList<>();
    }

    public ResearchProject(String topic) {
        this.topic = topic;
        this.publishedPapers = new ArrayList<>();
        this.participants = new ArrayList<>();
    }

    public String getTopic() { return topic; }
    public List<ResearchPaper> getPublishedPapers() { return publishedPapers; }
    public List<User> getParticipants() { return participants; }

    public void setTopic(String topic) { this.topic = topic; }

    public void addParticipant(User u) {
        if (u != null && !participants.contains(u)) {
            participants.add(u);
        }
    }

    public void addPaper(ResearchPaper paper) {
        if (paper != null && !publishedPapers.contains(paper)) {
            publishedPapers.add(paper);
        }
    }

    @Override
    public String toString() {
        return String.format("ResearchProject[Topic: %s, Participants: %d, Papers: %d]",
                topic, participants.size(), publishedPapers.size());
    }
}
