package org.example;

import java.util.ArrayList;
import java.util.List;

public class Member {

    private final int id;
    private final String name;
    private final String contact;
    private final List<Loan> activeLoans;
    private static final int MAX_ACTIVE_LOANS = 3;

    public Member(int id, String name, String contact) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.activeLoans = new ArrayList<>();
    }

    private boolean canBorrow() {
        return activeLoans.size() < MAX_ACTIVE_LOANS;
    }

    public void addLoan(Loan loan) {
        if (!canBorrow()) {
            throw new IllegalStateException("You can't borrow more than " + MAX_ACTIVE_LOANS + " books.");
        }
        activeLoans.add(loan);
    }

    public void removeLoan(Loan loan) {
        activeLoans.remove(loan);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public List<Loan> getActiveLoans() {
        return List.copyOf(activeLoans);
    }
}
