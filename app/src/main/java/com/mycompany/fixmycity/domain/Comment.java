package com.mycompany.fixmycity.domain;

import androidx.annotation.NonNull;

import java.time.LocalDate;

public class Comment {

    private int commentId;
    private User author;
    private String text;
    private LocalDate commentedAt;
    private String systemname; //gia ton deytero constructor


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

    public Comment(User author, String text) {
        this.author = author;
        this.text = text;
        this.commentedAt = LocalDate.now();
    }

    //constructor gia tin dimiourgia sxoliwn apo to idio to systima, px stin kataggelia

    public Comment(String systemname, String text ) {
        this.systemname = systemname;
        this.text = text;
    }

    @Override
    public String toString(){
        return author.getFirstName() + " " + author.getLastName()
                + " (" + commentedAt + "): " + text;
    }
}
