package com.mycompany.fixmycity.domain;

import androidx.annotation.NonNull;

import java.time.LocalDate;

public class Comment {

    private int commentId;
    private User author;
    private String text;
    private LocalDate commentedAt;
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

    // Constructor for regular user comments
    public Comment(User author, String text, boolean isSecret) {
        this.author = author;
        this.text = text;
        this.commentedAt = LocalDate.now();
        this.isSecret = isSecret;
    }

    // Overloaded constructor for non-secret user comments
    public Comment(User author, String text) {
        this(author, text, false);
    }

    // NEW: Constructor for system-generated comments
    public Comment(String text) {
        this.author = null; // System comments have no specific user author
        this.text = text;
        this.commentedAt = LocalDate.now();
        this.isSecret = false;
    }

    @Override
    public String toString(){
        String authorName = "System";
        if (author != null) {
            authorName = author.getFullName();
        }
        String prefix = isSecret ? "[SECRET] " : "";
        return prefix + authorName + " (" + commentedAt + "): " + text;
    }
}
