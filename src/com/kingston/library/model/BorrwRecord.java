package com.kingston.library.model;

import java.util.Date;

public class BorrwRecord {
    private String userId;
    private Date borrowDate;
    private Date dueDate;
    private Date returnDate;

    public BorrwRecord(String userId, Date borrowDate, Date dueDate) {
        this.userId = userId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public String getUserId() { return userId; }
    public Date getBorrowDate() { return borrowDate; }
    public Date getDueDate() { return dueDate; }
    public Date getReturnDate() { return returnDate; }
    public void setReturnDate(Date date) { this.returnDate = date; }
}