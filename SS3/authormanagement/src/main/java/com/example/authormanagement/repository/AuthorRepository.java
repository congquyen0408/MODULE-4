package com.example.authormanagement.repository;

import com.example.authormanagement.model.Author;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AuthorRepository {
    private final List<Author> authors;
    // Khoi tao du lieu mau
    public AuthorRepository() {
        authors = new ArrayList<>();
        authors.add(new Author(
                1,
                "Nguyễn Nhật Ánh",
                "nna@email.com"
                ));
        authors.add(new Author(
                2,
                "Nam Cao",
                "namcao@email.com"
        ));
        authors.add(new Author(
                3,
                "Tô Hoài",
                "tohoai@email.com"
        ));
    }

    // Lay toan bo danh sach tac gia
    public List<Author> findAll() {
        return authors;
    }

    // Them tac gia moi vao danh sach
    public void save(Author author) {
        authors.add(author);
    }

    // Tim tac gia theo ID

    public Author findById(int id) {
        for (Author author : authors) {
            if (author.getId() == id) {
                return author;
            }
        }
        return null;
    }

    // Xoa tac gia theo ID
    public void delete(int id) {
        authors.removeIf(a -> a.getId() == id);
    }
}
