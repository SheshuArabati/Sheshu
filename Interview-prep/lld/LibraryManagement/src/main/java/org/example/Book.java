package org.example;

import java.time.LocalDate;

public abstract class Book {

    private final int id;
    private final String name;
    private final String author;
    private final LocalDate releasedOn;

    public Book(int id, String name, String author, LocalDate releasedOn) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.releasedOn = releasedOn;
    }

    public abstract boolean isAvailable();

    public abstract void onBorrowed();

    public abstract void onReturned();

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public LocalDate getReleasedOn() {
        return releasedOn;
    }
}
