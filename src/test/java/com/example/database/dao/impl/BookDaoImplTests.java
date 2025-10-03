package com.example.database.dao.impl;

import com.example.database.DAO.impl.BookDaoImpl;
import com.example.database.TestDatautil;
import com.example.database.domain.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)

public class BookDaoImplTests {


    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private BookDaoImpl underTest;

    @Test
    public void testThatCreateBookGeneratesCorrectSQl(){
        Book book = TestDatautil.createTestBookA();

        underTest.create(book);

        verify(jdbcTemplate).update(eq("INSERT INTO books(isbn,title,author_id) VALUES (?,?,?)"),eq("id"),eq("Titlu"),eq(1L));

    }

    @Test
    public void testThatFindOneOneBookGeneratesCorrectSql(){
        underTest.findOne("id");

        verify(jdbcTemplate).query(eq("Select isbn, title, author_id from books where isbn = ? limit 1"), ArgumentMatchers.<BookDaoImpl.BookRowMapper>any(),eq("id"));
    }

    @Test
    public void testThatFindOneGeneratesCorrectSql(){
        underTest.find();

        verify(jdbcTemplate).query(eq("Select isbn, title, author_id from books"), ArgumentMatchers.<BookDaoImpl.BookRowMapper>any());

    }

    @Test
    public void testThatUpdateGeneratesCorrectSql(){
        Book book = TestDatautil.createTestBookA();
        underTest.update(book);

        verify(jdbcTemplate).update(eq("UPDATE books SET isbn = ?, title = ?, author_id = ? where isbn = ?") , eq(book.getIsbn()) , eq(book.getTitle()) , eq(book.getAuthor_id()), eq(book.getIsbn()));
    }

    @Test
    public void testThatDeleteGeneratesCorrectSql(){
        underTest.delete("id");

        verify(jdbcTemplate).update(eq("DELETE FROM books WHERE isbn = ?"), eq("id"));
    }
}
