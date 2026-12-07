package org.example;

import java.time.LocalDate;

public class PrintedBook extends Book {

    private boolean isDamaged;
    private boolean isBorrowed;

    public PrintedBook(int id, String name, String author, LocalDate releasedOn) {
        super(id, name, author, releasedOn);
    }

    @Override
    public void onBorrowed() {
        isBorrowed = true;
    }

    @Override
    public void onReturned() {
        isBorrowed = false;
    }

    public void markDamaged() {
        isDamaged = true;
    }

    @Override
    public boolean isAvailable() {
        return !isBorrowed && !isDamaged;
    }
}
