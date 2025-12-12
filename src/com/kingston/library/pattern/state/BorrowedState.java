package com.kingston.library.pattern.state;

import com.kingston.library.model.Book;
public class BorrowedState extends BookState {
    public BorrowedState(Book book) {
        super(book);
    }

    @Override
    public boolean borrow() {
        return false;
    }

    @Override
    public boolean returnBook() {
        if (book.getReservations().size() > 0) {
            book.setState(new ReservedState(book));
        } else {
            book.setState(new AvailableState(book));
        }
        return true;
    }

    @Override
    public boolean reserve() {
        return true;
    }

    @Override
    public String getStatus() {
        return "Borrowed";
    }
}