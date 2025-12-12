package com.kingston.library.pattern.builder;

import com.kingston.library.model.Book;
import java.util.*;

public class BookBuilder {
    private Book book;

    public BookBuilder() {
        this.book = new Book();
    }

    public BookBuilder setBasicInfo(String id, String title, String author, String category, String isbn) {
        book.setId(id);
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);
        book.setIsbn(isbn);
        return this;
    }

    public BookBuilder setMetadata(String edition, List<String> tags) {
        book.setEdition(edition);
        if (tags != null) {
            book.setTags(tags);
        }
        return this;
    }

    public Book build() {
        return book;
    }
}
