package com.example.authormanagement.controller;

import com.example.authormanagement.model.Author;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.authormanagement.service.AuthorService;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {
    private final AuthorService authorService;
    // Constructor Injection
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    // GET /authors - Lay danh sach tac gia
    @GetMapping
    public List<Author> getAllAuthors(){
        return authorService.getAllAuthors();
    }

    // POST /authors - Them moi tac gia
    @PostMapping
    public Author createAuthor(@RequestBody Author author) {
        return authorService.createAuthor(author);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAuthorById(@PathVariable("id") int id) {
        Author author = authorService.getAuthorById(id);

        if (author == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tim thấy tác giả với ID: " + id);
        }
        return ResponseEntity.ok(author);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAuthor(@PathVariable("id") int id, @RequestBody Author request) {
        Author author = authorService.updateAuthor(id, request);

        if (author == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy tác giả với ID: " + id);
        }

        return ResponseEntity.ok(author);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAuthor(@PathVariable("id") int id) {
        // Goi Service de kiem tra va xoa tac gia
        boolean result = authorService.deleteAuthor(id);

        // Neu khong xoa duoc, kiem tra nguyen nhan
        if (!result) {
            Author author = authorService.getAuthorById(id);

            // Khong tim thay tac gia
            if (author == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy tác giả với ID: " + id);
            }

            // Tac gia la Admin, khong xoa duoc
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Lỗi: Không thể xóa tác giả có vai trò Admin");
        }

        // Xoa thanh cong
        return ResponseEntity.ok("Xóa thành công!");
    }

    // Tim kiem tac gia theo ten
    @GetMapping("/search")
    public List<Author> searchAuthors(@RequestParam("name") String keyword) {
        return authorService.searchAuthors(keyword);
    }
}
