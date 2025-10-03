package com.example.database.DAO;

import com.example.database.domain.Author;

import java.util.List;
import java.util.Optional;

public interface AuthorDAO {
    void create(Author author);

    Optional<Author> findOne(long l);

    List<Author> find();

    void update(Author author );

    void delete(long l);
}
