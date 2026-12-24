
package com.example.librarymanagementjpa;

import com.example.librarymanagementjpa.entity.Author;
import com.example.librarymanagementjpa.repository.AuthorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Optional;
import java.util.List;
import com.example.librarymanagementjpa.entity.Book;
import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;

    public DataInitializer(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }


    @Override
    public void run(String... args) {

        Long authorId = 3L; // Thay bằng ID thực tế của Nguyen Van B

        Author author = authorRepository.findById(authorId)
                .orElse(null);

        if (author != null) {
            authorRepository.delete(author);
            System.out.println("Author and Books deleted!");
        } else {
            System.out.println("Author not found!");
        }
    }

}
