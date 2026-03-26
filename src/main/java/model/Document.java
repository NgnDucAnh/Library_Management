package model;

import java.time.LocalDate;

public class Document {
    private String id;
    private String author;
    private String name;
    private String type; 
    private String publisher;
    private LocalDate publishdate;
    private int availableCopyCount;

    public Document() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public LocalDate getPublishdate() { return publishdate; }
    public void setPublishdate(LocalDate publishdate) { this.publishdate = publishdate; }
    public int getAvailableCopyCount() {
        return availableCopyCount;
    }
    public void setAvailableCopyCount(int availableCopyCount) {
        this.availableCopyCount = availableCopyCount;
    }
}