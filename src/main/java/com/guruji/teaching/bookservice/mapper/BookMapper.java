package com.guruji.teaching.bookservice.mapper;

import com.guruji.teaching.bookservice.entity.Book;

import java.util.function.BiFunction;
import java.util.function.Function;

public class BookMapper {

    public static final Function<Book, com.guruji.teaching.bookservice.model.Book> TO_MODEL = new Function<Book, com.guruji.teaching.bookservice.model.Book>() {
        @Override
        public com.guruji.teaching.bookservice.model.Book apply(Book book) {
            return new com.guruji.teaching.bookservice.model.Book.Builder()
                    .id(book.getId())
                    .isbn(book.getIsbn())
                    .name(book.getName())
                    .author(book.getAuthor())
                    .year(book.getYear())
                    .price(book.getPrice())
                    .build();
        }
    };

    public static final Function<com.guruji.teaching.bookservice.model.Book, Book> TO_ENTITY = new Function<com.guruji.teaching.bookservice.model.Book, Book>() {
        @Override
        public Book apply(com.guruji.teaching.bookservice.model.Book book) {
            return new Book(book.getId(), book.getIsbn(), book.getName(), book.getAuthor(), book.getYear(), book.getPrice());
        }
    };

    public static final BiFunction<Book, com.guruji.teaching.bookservice.model.Book,Book> TO_UPDATE=new BiFunction<Book, com.guruji.teaching.bookservice.model.Book, Book>() {
        @Override
        public Book apply(Book book, com.guruji.teaching.bookservice.model.Book book2) {
            book.setAuthor(book2.getAuthor());
            book.setIsbn(book2.getIsbn());
            book.setName(book2.getName());
            book.setPrice(book2.getPrice());
            book.setYear(book2.getYear());
            return book;
        }
    };
}
