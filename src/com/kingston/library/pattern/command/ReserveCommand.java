package com.kingston.library.pattern.command;

import com.kingston.library.model.*;
public class ReserveCommand implements Command {
    private Book book;
    private User user;

    public ReserveCommand(Book book, User user) {
        this.book = book;
        this.user = user;
    }

    @Override
    public boolean execute() {
        if (book.reserve()) {
            book.getReservations().add(new Reservation(user.getId()));
            return true;
        }
        return false;
    }

    @Override
    public String getLog() {
        return "RESERVE: " + user.getName() + " reserved '" + book.getTitle() + "'";
    }
}