package com.university.library.model;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private int id;
    private String name;
    private int maxLoans;
    private List<String> borrowedBookIsbns;

    public Member() {
        borrowedBookIsbns = new ArrayList<>();
    }

    public Member(String name, int maxLoans) {
        this.name = name;
        setMaxLoans(maxLoans);
        this.borrowedBookIsbns = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getMaxLoans() { return maxLoans; }
    public void setMaxLoans(int maxLoans) {
        if (maxLoans < 1 || maxLoans > 10)
            throw new IllegalArgumentException("maxLoans must be between 1 and 10");
        this.maxLoans = maxLoans;
    }

    public List<String> getBorrowedBookIsbns() { return borrowedBookIsbns; }
    public void setBorrowedBookIsbns(List<String> borrowedBookIsbns) { this.borrowedBookIsbns = borrowedBookIsbns; }
}
