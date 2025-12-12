package com.kingston.library.pattern.decorator;

import com.kingston.library.model.Book;
public class FeaturedDecorator extends BookDecorator {
    public FeaturedDecorator(Book book) {
        super(book);
    }

    @Override
    public String getDescription() {
        return "FEATURED: " + book.getTitle();
    }
}