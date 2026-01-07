package com.mycompany.fixmycity.domain;

import androidx.annotation.NonNull;

import java.time.LocalDate;

public class Comment {

    private int commentId;
    private User author;
    private String text;
    private LocalDate commentedAt;
    private String systemname; 
    private boolean isSecret; // Flag for internal employee comments

    public int getCommentId() {
        return commentId;
    }
    public User getAuthor() {
        return author;
    }
    public String getText() {
        return text;
    }

    public LocalDate getCommentedAt() {
        return commentedAt;
    }

    public boolean isSecret() {
        return isSecret;
    }

    public void setSecret(boolean secret) {
        isSecret = secret;
    }

    public Comment(User author, String text) {
        this(author, text, false);
    }

    public Comment(User author, String text, boolean isSecret) {
        this.author = author;
        this.text = text;
        this.commentedAt = LocalDate.now();
        this.isSecret = isSecret;
    }

    public Comment(String systemname, String text ) {
        this.systemname = systemname;
        this.text = text;
        this.isSecret = false;
    }

    @Override
    public String toString(){
        String prefix = isSecret ? "[SECRET] " : "";
        return prefix + (author != null ? author.getFullName() : systemname)
                + " (" + commentedAt + "): " + text;
    }
}
