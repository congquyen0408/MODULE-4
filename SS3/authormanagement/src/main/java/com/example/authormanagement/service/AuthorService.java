package com.example.authormanagement.service;


import com.example.authormanagement.model.Author;
import com.example.authormanagement.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;

    // Constructor Injection
    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    // Lay danh sach tac gia
    public List<Author> getAllAuthors(){
        return authorRepository.findAll();
    }

    // Them moi tac gia
    public Author createAuthor(Author author) {
        authorRepository.save(author);
        return author;
    }

    // Tim tac gia theo ID
    public Author getAuthorById(int id) {
        return authorRepository.findById(id);
    }

    // Cap nhat thong tin tac gia
    public Author updateAuthor(int id, Author request) {
        // Tim tac gia theo ID
        Author author = authorRepository.findById(id);
        // Neu khong tim thay
        if (author == null) {
            return null;
        }

        //Cap nhat thong tin
        author.setName(request.getName());
        author.setEmail(request.getEmail());

        return author;
    }

    // Xoa tac gia theo ID
    public boolean deleteAuthor(int id) {
        // Tim tac gia theo ID
        Author author = authorRepository.findById(id);

        // Khong tin thay tac gia
        if (author == null) {
            return false;
        }

        // Kiem tra tac gia co phai Admin khong
        if (author.getName().equalsIgnoreCase("Admin")) {
            return false;
        }

        // Neu hop le thi thuc hien xoa
        authorRepository.delete(id);
        return true;
    }

    // Tim kiem tac gia theo ten
    public List<Author> searchAuthors(String keyword) {
        // Danh sach chua ket qua tim kiem
        List<Author> result = new ArrayList<>();

        // Chuan hoa tu khoa ve chu thuong
        String lowerKeyword = keyword.toLowerCase();

        // Duyet toan bo danh sach tac gia
        for (Author author : authorRepository.findAll()) {
            // Chuan hoa ten tac gia ve chu thuong
            String lowerName = author.getName().toLowerCase();

            // Kiem tra ten co chua tu khoa khong
            if (lowerName.contains(lowerKeyword)) {
                result.add(author);
            }
        }
        return result;
    }
}
