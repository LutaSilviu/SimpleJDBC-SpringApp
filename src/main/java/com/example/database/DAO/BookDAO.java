package com.example.database.DAO;

import com.example.database.domain.Book;

import java.util.List;
import java.util.Optional;

public interface BookDAO {
    void create(Book book);

    Optional<Book> findOne(String isbn);

    List<Book> find();

    void update(Book book);

    void delete(String isbn);
}
