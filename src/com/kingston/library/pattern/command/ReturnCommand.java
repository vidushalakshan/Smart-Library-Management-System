package com.kingston.library.pattern.command;

import com.kingston.library.model.*;
public class ReturnCommand implements Command {
    private Book book;
    private User user;

    public ReturnCommand(Book book, User user) {
        this.book = book;
        this.user = user;
    }

    @Override
    public boolean execute() {
        if (book.returnBook()) {
            book.setCurrentBorrower(null);
            book.setDueDate(null);
            user.getBorrowedBooks().remove(book.getId());
            return true;
        }
        return false;
    }

    @Override
    public String getLog() {
        return "RETURN: " + user.getName() + " returned '" + book.getTitle() + "'";
    }
}