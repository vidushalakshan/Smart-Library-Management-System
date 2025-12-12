package com.kingston.library.pattern.decorator;

import com.kingston.library.model.Book;
public class RecommendedDecorator extends BookDecorator {
    public RecommendedDecorator(Book book) {
        super(book);
    }

    @Override
    public String getDescription() {
        return "RECOMMENDED: " + book.getTitle();
    }
}