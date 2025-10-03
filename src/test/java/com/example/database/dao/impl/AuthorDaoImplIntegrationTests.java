package com.example.database.dao.impl;

import com.example.database.DAO.AuthorDAO;
import com.example.database.DAO.impl.AuthorDaoImpl;
import com.example.database.TestDatautil;
import com.example.database.domain.Author;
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
public class AuthorDaoImplIntegrationTests {

    @Autowired
    public AuthorDaoImplIntegrationTests(AuthorDaoImpl underTest){
        this.underTest = underTest;
    }

    private AuthorDaoImpl underTest;
    @Test
    public void testThatAuthorCanBeCreatedAndRecalled(){
        Author author = TestDatautil.createTestAuthorA();
        underTest.create(author);

        Optional<Author> result = underTest.findOne(author.getId());

        assertThat(result).isPresent();

        assertThat(result.get()).isEqualTo(author);
    }


    @Test
    public void testThatMultipleAuthorsCanBeCreatedAndRecalled(){
        Author authorA = TestDatautil.createTestAuthorA();
        Author authorB = TestDatautil.createTestAuthorB();

        underTest.create(authorA);
        underTest.create(authorB);

        List<Author> authorList =  underTest.find();

        assertThat(authorList).isNotEmpty();

        assertThat(authorList).hasSize(2);

        assertThat(authorList).isEqualTo(List.of(authorA,authorB));

        assertThat(authorList).containsExactly(authorA,authorB);
    }

    @Test
    public void testThatAuthorCanBeCreatedThenUpdated(){
        Author author = TestDatautil.createTestAuthorA();
        Author author1 =TestDatautil.createTestAuthorB();
        author1.setId(author.getId());

        underTest.create(author);

        underTest.update(author1);

        Optional<Author> author2 = underTest.findOne(author.getId());

        assertThat(author2).isPresent();

        assertThat(author2.get()).isEqualTo(author1);
    }

    @Test
    public void testThatAuthorCanBeDeleted(){
        Author author = TestDatautil.createTestAuthorA();

        underTest.create(author);

        underTest.delete(author.getId());

        Optional<Author> result = underTest.findOne(author.getId());

        assertThat(result).isNotPresent();
    }
}
