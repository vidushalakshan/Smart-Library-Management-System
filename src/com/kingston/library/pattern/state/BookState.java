package com.kingston.library.pattern.state;

import com.kingston.library.model.Book;
public abstract class BookState {
    protected Book book;

    public BookState(Book book) {
        this.book = book;
    }

    public abstract boolean borrow();
    public abstract boolean returnBook();
    public abstract boolean reserve();
    public abstract String getStatus();
}