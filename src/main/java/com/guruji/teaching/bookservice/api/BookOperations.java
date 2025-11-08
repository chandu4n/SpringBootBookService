package com.guruji.teaching.bookservice.api;

import com.guruji.teaching.bookservice.model.Book;

import java.util.List;
import java.util.UUID;

public interface BookOperations {

    List<Book> getBooks();

    Book addBook(Book book);

    void deleteBook(UUID id);

    Book updateBook(UUID id, Book book);
}
