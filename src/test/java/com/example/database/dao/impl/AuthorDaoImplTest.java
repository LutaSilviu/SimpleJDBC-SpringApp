package com.example.database.dao.impl;

import com.example.database.DAO.impl.AuthorDaoImpl;
import com.example.database.TestDatautil;
import com.example.database.domain.Author;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class  AuthorDaoImplTest {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private AuthorDaoImpl underTest;

    @Test
    public void testThatCreateAuthorGeneratesCorrectSql(){
        Author author = TestDatautil.createTestAuthorA();
        underTest.create(author);

        verify(jdbcTemplate).update(eq("INSERT INTO authors (id, name, age) VALUES (?,?,?)"),
                eq(1L),eq("Abig"),eq(56));
    }

    @Test
    public void testThatFindOneGeneratesTheCorrectSql(){

        underTest.findOne(1L);

        verify(jdbcTemplate).query(eq("SELECT id,name,age FROM authors WHERE id = ? limit 1"), ArgumentMatchers.<AuthorDaoImpl.AuthorRowMapper>any(),eq(1L));

    }

    @Test
    public void testThatFindManyGeneratesTheCorrectSql(){
        underTest.find();

        verify(jdbcTemplate).query(eq("SELECT id, name, age FROM authors"), ArgumentMatchers.<AuthorDaoImpl.AuthorRowMapper>any());
    }

    @Test
    public void testThatUpdateGeneratesTheCorrectSQL(){
        Author author = TestDatautil.createTestAuthorA();
        underTest.update(author);

        verify(jdbcTemplate).update(eq("UPDATE authors set id = ?, name = ?, age = ? where id = ?"),eq(1L),eq("Abig"),eq(56), eq(1L));
    }

    @Test
    public void testThatDeleteGeneratesTheCorrectSQL(){
        underTest.delete(1L);

        verify(jdbcTemplate).update(eq("Delete from authors where id = ?"), eq(1L));
    }
}
