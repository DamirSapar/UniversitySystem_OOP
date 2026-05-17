package academic;

import java.io.*;
import java.util.*;

/**
 * Represents a scheduled academic session such as a lecture or practice.
 * Stores information about the lesson type, topic, timing, and location.
 * Helps in managing the course schedule for both students and teachers.
 */
import java.io.Serializable;
import java.util.Date;

import utils.lessonType;

public class Lesson implements Serializable {
    private static final long serialVersionUID = 1L;

    private lessonType lessonType;
    private String topic;
    private Date startTime;
    private Date endTime;
    private String room;

    public Lesson() {}

    public Lesson(lessonType lessonType, String topic, Date startTime, Date endTime, String room) {
        this.lessonType = lessonType;
        this.topic = topic;
        this.startTime = startTime;
        this.endTime = endTime;
        this.room = room;
    }

    public lessonType getLessonType() { return lessonType; }
    public void setLessonType(lessonType lessonType) { this.lessonType = lessonType; }
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    public Date getEndTime() { return endTime; }
    public void setEndTime(Date endTime) { this.endTime = endTime; }
    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }
}
