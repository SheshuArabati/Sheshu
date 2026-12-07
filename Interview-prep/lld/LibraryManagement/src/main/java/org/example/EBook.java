package org.example;

import java.time.LocalDate;

public class EBook extends Book {

    private final double fileSizeInMb;

    public EBook(int id, String name, String author, LocalDate releasedOn, double fileSizeInMb) {
        super(id, name, author, releasedOn);
        this.fileSizeInMb = fileSizeInMb;
    }

    public double getFileSize() {
        return fileSizeInMb;
    }

    @Override
    public boolean isAvailable() {
        return true;
    }

    @Override
    public void onBorrowed() {

    }

    @Override
    public void onReturned() {

    }
}
