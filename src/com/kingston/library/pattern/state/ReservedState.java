package com.kingston.library.pattern.state;

import com.kingston.library.model.Book;
public class ReservedState extends BookState {
    public ReservedState(Book book) {
        super(book);
    }

    @Override
    public boolean borrow() {
        return false;
    }

    @Override
    public boolean returnBook() {
        book.setState(new AvailableState(book));
        return true;
    }

    @Override
    public boolean reserve() {
        return false;
    }

    @Override
    public String getStatus() {
        return "Reserved";
    }
}