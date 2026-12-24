
package com.example.librarymanagementjpa;

import com.example.librarymanagementjpa.entity.Author;
import com.example.librarymanagementjpa.repository.AuthorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Optional;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AuthorRepository authorRepository;

    public DataInitializer(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }



    @Override
    public void run(String... args) {

        boolean exists = authorRepository.existsByName("Nguyen Van An");

        System.out.println("Author exists: " + exists);
    }

}
