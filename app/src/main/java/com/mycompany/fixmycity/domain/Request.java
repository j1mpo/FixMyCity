package com.mycompany.fixmycity.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Request {

    private final int requestId;
    private String title;
    private String description;
    private final Category category;
    private RequestStatus status;
    private final LocalDate createdAt;
    private LocalDate completedAt;
    private final Citizen reporter;
    private int upvotes;
    private int reportsCounter;
    List<Comment> comments = new ArrayList<>();

    //getters
    public int getRequestId() {
        return requestId;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public Category getCategory() {
        return category;
    }
    public RequestStatus getStatus() {
        return status;
    }
    public LocalDate getCreatedAt() {
        return createdAt;
    }
    public LocalDate getCompletedAt() {
        return completedAt;
    }
    public Citizen getReporter() {
        return reporter;
    }
    public int getVotes() {
        return upvotes;
    }
    public int getReportsCounter() {
        return reportsCounter;
    }
    public List<Comment> getComments() { return comments; }

    //setters
    public void setStatus(RequestStatus status) {
        this.status = status;
        if (status == RequestStatus.Completed) {
            this.completedAt = LocalDate.now();
        }
    }
    public void setCompletedAt(LocalDate completedAt) { this.completedAt = completedAt; }
    public void addUpvote(){ upvotes += 1 ; }
    public void addReport() { reportsCounter += 1; }
    public void setUpvotes(int upvotes) { this.upvotes = upvotes; }
    public void setReportsCounter(int reportsCounter) { this.reportsCounter = reportsCounter; }
    public void addComment(Comment c) { comments.add(c); }
    public boolean checkReopenCondition() { return reportsCounter>=10; }

    //constructor
    public Request(int requestId, String title, String description,
                   Category category, Citizen reporter){
        this.requestId = requestId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.reporter = reporter;
        this.createdAt = LocalDate.now();
       // this.completedAt = nu;
        this.status = RequestStatus.SubmittedAndPending;
        this.upvotes = 0;
        this.reportsCounter = 0;
        this.comments = getComments();
    }

}
