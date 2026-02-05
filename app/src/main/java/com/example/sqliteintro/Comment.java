package com.example.sqliteintro;

import androidx.annotation.NonNull;

public class Comment {
    private int id;
    private String name;
    private String text;

    public Comment(String name, String text) {
        this.name = name;
        this.text = text;
    }

    public Comment(int id, String name, String text) {
        this.id = id;
        this.name = name;
        this.text = text;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @NonNull
    @Override
    public String toString() {
        return name;
    }
}
