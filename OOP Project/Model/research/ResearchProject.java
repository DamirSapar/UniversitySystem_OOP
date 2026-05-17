package research;
import java.io.*;
import java.io.Serializable;
import java.util.*;

import users.User;
import utils.NotAResearcherException;

public class ResearchProject implements Serializable {
    private static final long serialVersionUID = 1L;

    private String topic;
    private List<ResearchPaper> publishedPapers = new ArrayList<>();
    private List<User> participants = new ArrayList<>();

    public ResearchProject() {}
    public ResearchProject(String topic) { this.topic = topic; }

    public String getTopic() { return topic; }
    public List<ResearchPaper> getPublishedPapers() { return publishedPapers; }
    public List<User> getParticipants() { return participants; }
    public void setTopic(String topic) { this.topic = topic; }

    public void addParticipant(User u) {
        if (!(u instanceof ResearcherDecorator)) {
            throw new NotAResearcherException("Only ResearcherDecorator users can join research projects.");
        }
        if (!participants.contains(u)) participants.add(u);
        ((ResearcherDecorator) u).addProject(this);
    }

    public void addPaper(ResearchPaper paper) {
        if (paper != null && !publishedPapers.contains(paper)) publishedPapers.add(paper);
    }

    @Override
    public String toString() {
        return String.format("ResearchProject[topic=%s, participants=%d, papers=%d]", topic, participants.size(), publishedPapers.size());
    }
}
