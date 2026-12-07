package org.example;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Library {

    private final Map<Integer, Member> members;
    private final Map<Integer, Book> books;
    private static final int LOAN_PERIOD_DAYS = 14;

    public Library() {
        this.members = new HashMap<>();
        this.books = new HashMap<>();
    }

    public void addMember(Member member) {
        Member existingMember = members.get(member.getId());
        if (existingMember != null) {
            throw new IllegalStateException("Member id already exists");
        }
        members.put(member.getId(), member);
    }

    public void addBook(Book book) {
        Book existingBook = books.get(book.getId());
        if (existingBook != null) {
            throw new IllegalStateException("Book id already exists");
        }
        books.put(book.getId(), book);
    }

    public void borrowBook(int memberId, int bookId) {
        Member member = findMember(memberId);
        Book book = findBook(bookId);
        if (!book.isAvailable()) {
            throw new IllegalStateException("Book isn't available");
        }
        boolean hasAlready = member.getActiveLoans().stream()
                .anyMatch(l -> l.getBook().getId() == bookId);
        if (hasAlready) {
            throw new IllegalStateException("Member already has this book");
        }
        LocalDate dueDate = LocalDate.now().plusDays(LOAN_PERIOD_DAYS);
        Loan loan = new Loan(book, dueDate);
        member.addLoan(loan);
        book.onBorrowed();
        System.out.println(book.getName() + " borrowed by " + member.getName());
    }

    public void returnBook(int memberId, int bookId) {
        Member member = findMember(memberId);
        Book book = findBook(bookId);
        Loan loan = member.getActiveLoans().stream()
                .filter(l -> l.getBook().getId() == bookId)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("The Book isn't borrowed by this member"));
        member.removeLoan(loan);
        book.onReturned();
        loan.markReturned(LocalDate.now());
        System.out.println(book.getName() + " returned by " + member.getName());
    }

    private Member findMember(int memberId) {
        Member member = members.get(memberId);
        if (member == null) {
            throw new IllegalArgumentException("Member doesn't exist");
        }
        return member;
    }

    private Book findBook(int bookId) {
        Book book = books.get(bookId);
        if (book == null) {
            throw new IllegalArgumentException("Book doesn't exist");
        }
        return book;
    }
}
