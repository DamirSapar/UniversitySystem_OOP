package management;

import java.io.*;
import java.util.*;

/**
 * Represents a digital document within the system, such as a Course Syllabus.
 * Stores file metadata including name, content summary, and the timestamp of upload.
 */
import java.io.Serializable;
import java.util.Date;

public class File implements Serializable {
    private static final long serialVersionUID = 1L;

    private String fileName;
    private String content;
    private Date uploadDate = new Date();

    public File() {}

    public File(String fileName, String content) {
        this.fileName = fileName;
        this.content = content;
        this.uploadDate = new Date();
    }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Date getUploadDate() { return uploadDate; }
    public void setUploadDate(Date uploadDate) { this.uploadDate = uploadDate; }
}
