package com.example.database.DAO.impl;

import com.example.database.DAO.AuthorDAO;
import com.example.database.domain.Author;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
@Component
public class AuthorDaoImpl implements AuthorDAO {

    private final JdbcTemplate jdbcTemplate;

    public AuthorDaoImpl(final JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void create(Author author) {
        jdbcTemplate.update("INSERT INTO authors (id, name, age) VALUES (?,?,?)",author.getId(),author.getName(),author.getAge());
    }

    @Override
    public Optional<Author> findOne(long authorId) {
        List<Author> results = jdbcTemplate.query("SELECT id,name,age FROM authors WHERE id = ? limit 1",new AuthorRowMapper(),authorId);
        return results.stream().findFirst();
    }

    @Override
    public List<Author> find() {
        return jdbcTemplate.query("SELECT id, name, age FROM authors" ,new AuthorRowMapper());


    }

    @Override
    public void update(Author author) {
        jdbcTemplate.update("UPDATE authors set id = ?, name = ?, age = ? where id = ?",author.getId(),author.getName(),author.getAge(), author.getId());
    }

    @Override
    public void delete(long id) {
        jdbcTemplate.update("Delete from authors where id = ?", id);

    }

    public static class AuthorRowMapper implements RowMapper<Author>{

        @Override
        public Author mapRow(ResultSet rs, int rowNum) throws SQLException {
            return Author.builder().id(rs.getLong("id")).age(rs.getInt("age")).name(rs.getString("name")).build();
        }
    }
}
