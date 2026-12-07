package org.example;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Member sheshu = new Member(1, "Sheshu", "987654678");
        Member laya = new Member(2, "Laya", "56786232");

        PrintedBook dsa = new PrintedBook(1, "DSA", "kunal", LocalDate.of(2023, 12, 5));
        PrintedBook lld = new PrintedBook(2, "LLD", "kunal", LocalDate.of(2023, 12, 5));
        PrintedBook hld = new PrintedBook(3, "HLD", "kunal", LocalDate.of(2023, 12, 5));
        EBook python = new EBook(4, "PYTHON", "kunal", LocalDate.of(2023, 12, 5), 12);

        Library library = new Library();

        library.addMember(sheshu);
        library.addMember(laya);
        System.out.println("Members Added");

        // Add 4 printed books, 1 EBook, and 2 members.
        library.addBook(dsa);
        library.addBook(lld);
        library.addBook(hld);
        library.addBook(python);
        System.out.println("Books added");

//        Member A borrows 3 printed books. A fourth borrow should fail on the loan limit.
//        library.borrowBook(1, 1);
//        library.borrowBook(1, 2);
//        library.borrowBook(1, 3);
//        library.borrowBook(1, 4);

//        Member B tries to borrow one of A's books. This should fail as unavailable.
//        library.borrowBook(1, 1);
//        library.borrowBook(2, 1);

//        Both members borrow the same EBook. Both should succeed.
//        library.borrowBook(1, 4);
//        library.borrowBook(2, 4);

//        A returns one book, then B borrows it. This should succeed.
//        library.borrowBook(1, 2);
//        library.returnBook(1, 2);
//        library.borrowBook(2, 2);

//        Mark a printed book damaged and try to borrow it. This should fail.
//        hld.markDamaged();
//        library.borrowBook(1, 3);

//        Borrow same EBook by same user twice
//        library.borrowBook(1, 4);
//        library.borrowBook(1, 4);

        library.returnBook(1, 2);
    }
}