package org.example;

import java.time.LocalDate;

public class Loan {

    private final Book book;
    private final LocalDate borrowedOn;
    private final LocalDate dueDate;
    private LocalDate returnedOn;

    public Loan(Book book, LocalDate dueDate) {
        this.book = book;
        this.borrowedOn = LocalDate.now();
        this.dueDate = dueDate;
    }

    public void markReturned(LocalDate returnedDate) {
        if (this.returnedOn != null) {
            throw new IllegalStateException("It was already returned.");
        }
        this.returnedOn = returnedDate;
    }

    public boolean isOverDue() {
        LocalDate end = returnedOn != null ? returnedOn : LocalDate.now();
        return end.isAfter(dueDate);
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getBorrowedOn() {
        return borrowedOn;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnedOn() {
        return returnedOn;
    }
}
