package com.example.database.dao.impl;

import com.example.database.DAO.AuthorDAO;
import com.example.database.DAO.impl.BookDaoImpl;
import com.example.database.TestDatautil;
import com.example.database.domain.Author;
import com.example.database.domain.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BookDaoImplIntegrationTests {

    private BookDaoImpl underTest;
    private AuthorDAO authorDao;
    @Autowired
    public BookDaoImplIntegrationTests(BookDaoImpl underTest,AuthorDAO authorDao) {
        this.underTest = underTest;
        this.authorDao = authorDao;
    }

    @Test
    public void testThatBookCanBeCreatedAndRecalled(){
        Book book = TestDatautil.createTestBookA();
        Author author = TestDatautil.createTestAuthorA();
        book.setAuthor_id(author.getId());
        authorDao.create(author);
        underTest.create(book);

        Optional<Book> result = underTest.findOne(book.getIsbn());

        assertThat(result).isPresent();

        assertThat(result.get()).isEqualTo(book);

    }

    @Test
    public void testThatFindManyGeneratesCorrectList(){
        Author authorA = TestDatautil.createTestAuthorA();
        Author authorB = TestDatautil.createTestAuthorB();

        Book bookA = TestDatautil.createTestBookA();
        Book bookB = TestDatautil.createTestBookB();

        bookA.setAuthor_id(authorA.getId());
        bookB.setAuthor_id(authorB.getId());


        authorDao.create(authorA);
        authorDao.create(authorB);

        underTest.create(bookA);
        underTest.create(bookB);

        List<Book> result = underTest.find();

        assertThat(result).hasSize(2);

        assertThat(result).containsExactly(bookA,bookB);

    }

    @Test
    public  void  testThatBookCanBeCreatedThanUpdated(){
        Author author = TestDatautil.createTestAuthorA();
        authorDao.create(author);

        Book book = TestDatautil.createTestBookA();
        book.setAuthor_id(author.getId());

        underTest.create(book);

        book.setTitle("New Title");

        underTest.update(book);

        Optional<Book> result = underTest.findOne(book.getIsbn());

        assertThat(result).isPresent();

        assertThat(result.get()).isEqualTo(book);

    }

    @Test
    public void testThatBookCanBeDeleted(){
        Author author = TestDatautil.createTestAuthorA();
        authorDao.create(author);

        Book book = TestDatautil.createTestBookB();

        book.setAuthor_id(author.getId());

        underTest.create(book);

        underTest.delete(book.getIsbn());

        Optional<Book> result = underTest.findOne(book.getIsbn());

        assertThat(result).isNotPresent();
    }
}
