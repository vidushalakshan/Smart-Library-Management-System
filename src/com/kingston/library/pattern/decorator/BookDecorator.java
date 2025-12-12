package com.kingston.library.pattern.decorator;

import com.kingston.library.model.Book;
public abstract class BookDecorator {
    protected Book book;

    public BookDecorator(Book book) {
        this.book = book;
    }

    public abstract String getDescription();
}