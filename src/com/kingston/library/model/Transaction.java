package com.kingston.library.model;

import java.util.Date;
public class Transaction {
    private String id;
    private String type;
    private String bookId;
    private String userId;
    private Date date;
    private Date dueDate;

    public Transaction(String id, String type, String bookId, String userId) {
        this.id = id;
        this.type = type;
        this.bookId = bookId;
        this.userId = userId;
        this.date = new Date();
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public String getBookId() { return bookId; }
    public String getUserId() { return userId; }
    public Date getDate() { return date; }
    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date date) { this.dueDate = date; }
}
