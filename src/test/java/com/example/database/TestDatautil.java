package com.example.database;

import com.example.database.domain.Author;
import com.example.database.domain.Book;

public final class TestDatautil {

    private TestDatautil(){};


    public static Author createTestAuthorA() {
        return Author.builder().id(1L).name("Abig").age(56).build();
    }

    public static Author createTestAuthorB() {
        return Author.builder().id(2L).name("B").age(23).build();
    }

    public static Book createTestBookA() {
        return Book.builder().title("Titlu").author_id(1L).isbn("id").build();
    }

    public static Book createTestBookB() {
        return Book.builder().title("B").author_id(2L).isbn("asdas").build();
    }
}
