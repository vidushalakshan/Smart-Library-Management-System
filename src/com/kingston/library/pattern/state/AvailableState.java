package com.kingston.library.pattern.state;

import com.kingston.library.model.Book;
public class AvailableState extends BookState {
    public AvailableState(Book book) {
        super(book);
    }

    @Override
    public boolean borrow() {
        book.setState(new BorrowedState(book));
        return true;
    }

    @Override
    public boolean returnBook() {
        return false;
    }

    @Override
    public boolean reserve() {
        return false;
    }

    @Override
    public String getStatus() {
        return "Available";
    }
}