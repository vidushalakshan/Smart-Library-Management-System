package com.kingston.library.model;

import com.kingston.library.pattern.state.BookState;
import com.kingston.library.pattern.state.AvailableState;
import java.util.*;

public class Book {
    private String id;
    private String title;
    private String author;
    private String category;
    private String isbn;
    private String edition;
    private List<String> tags;
    private List<BorrwRecord> borrowHistory;
    private List<Reservation> reservations;
    private String currentBorrower;
    private Date dueDate;
    private BookState state;

    public Book() {
        this.tags = new ArrayList<>();
        this.borrowHistory = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.state = new AvailableState(this);
    }
    public void setState(BookState state) { this.state = state; }
    public String getStatus() { return state.getStatus(); }
    public boolean borrow() { return state.borrow(); }
    public boolean returnBook() { return state.returnBook(); }
    public boolean reserve() { return state.reserve(); }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getEdition() { return edition; }
    public void setEdition(String edition) { this.edition = edition; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public List<BorrwRecord> getBorrowHistory() { return borrowHistory; }
    public List<Reservation> getReservations() { return reservations; }

    public String getCurrentBorrower() { return currentBorrower; }
    public void setCurrentBorrower(String currentBorrower) { this.currentBorrower = currentBorrower; }

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
}