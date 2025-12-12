package com.kingston.library.pattern.command;

import com.kingston.library.model.*;
import java.util.Date;

public class BorrowCommand implements Command {
    private Book book;
    private User user;
    private Date dueDate;

    public BorrowCommand(Book book, User user, Date dueDate) {
        this.book = book;
        this.user = user;
        this.dueDate = dueDate;
    }

    @Override
    public boolean execute() {
        if (book.borrow()) {
            book.setCurrentBorrower(user.getId());
            book.setDueDate(dueDate);
            user.getBorrowedBooks().add(book.getId());
            book.getBorrowHistory().add(new BorrwRecord(user.getId(), new Date(), dueDate));
            return true;
        }
        return false;
    }

    @Override
    public String getLog() {
        return "BORROW: " + user.getName() + " borrowed '" + book.getTitle() + "'";
    }
}