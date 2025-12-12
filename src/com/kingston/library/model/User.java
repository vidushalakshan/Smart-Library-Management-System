package com.kingston.library.model;

import com.kingston.library.pattern.strategy.FineStrategy;
import java.util.*;

public class User {
    private String id;
    private String name;
    private String email;
    private String contact;
    private MembershipType membershipType;
    private List<String> borrowedBooks;
    private List<BorrwRecord> borrowHistory;
    private int borrowLimit;
    private int loanPeriod;
    private FineStrategy fineStrategy;

    public User(String id, String name, String email, String contact, MembershipType type) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.contact = contact;
        this.membershipType = type;
        this.borrowedBooks = new ArrayList<>();
        this.borrowHistory = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getContact() { return contact; }
    public MembershipType getMembershipType() { return membershipType; }
    public List<String> getBorrowedBooks() { return borrowedBooks; }
    public List<BorrwRecord> getBorrowHistory() { return borrowHistory; }
    public int getBorrowLimit() { return borrowLimit; }
    public void setBorrowLimit(int limit) { this.borrowLimit = limit; }
    public int getLoanPeriod() { return loanPeriod; }
    public void setLoanPeriod(int period) { this.loanPeriod = period; }
    public FineStrategy getFineStrategy() { return fineStrategy; }
    public void setFineStrategy(FineStrategy strategy) { this.fineStrategy = strategy; }
}
