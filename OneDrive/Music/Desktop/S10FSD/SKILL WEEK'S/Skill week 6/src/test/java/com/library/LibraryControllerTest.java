package com.library;

import com.library.controller.LibraryController;
import com.library.model.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

/**
 * LibraryControllerTest — Unit tests for all endpoints
 * Uses MockMvc to simulate HTTP requests without starting the real server.
 */
@WebMvcTest(LibraryController.class)
class LibraryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // Task 2 — /welcome
    @Test
    void testWelcome() throws Exception {
        mockMvc.perform(get("/api/library/welcome"))
               .andExpect(status().isOk())
               .andExpect(content().string(containsString("Welcome")));
    }

    // Task 3 — /count
    @Test
    void testCount() throws Exception {
        mockMvc.perform(get("/api/library/count"))
               .andExpect(status().isOk())
               .andExpect(content().string(not(emptyString())));
    }

    // Task 4 — /price
    @Test
    void testPrice() throws Exception {
        mockMvc.perform(get("/api/library/price"))
               .andExpect(status().isOk());
    }

    // Task 5 — /books
    @Test
    void testGetAllBooks() throws Exception {
        mockMvc.perform(get("/api/library/books"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$", isA(java.util.List.class)));
    }

    // Task 6 — /books/{id}
    @Test
    void testGetBookById() throws Exception {
        mockMvc.perform(get("/api/library/books/1"))
               .andExpect(status().isOk());
    }

    // Task 7 — /search?title=java
    @Test
    void testSearch() throws Exception {
        mockMvc.perform(get("/api/library/search").param("title", "java"))
               .andExpect(status().isOk())
               .andExpect(content().string(containsString("java")));
    }

    // Task 8 — /author/{name}
    @Test
    void testGetByAuthor() throws Exception {
        mockMvc.perform(get("/api/library/author/Kathy Sierra"))
               .andExpect(status().isOk())
               .andExpect(content().string(containsString("Kathy Sierra")));
    }

    // Task 9 — POST /addbook
    @Test
    void testAddBook() throws Exception {
        String json = """
            {
              "id": 99,
              "title": "Test Driven Development",
              "author": "Kent Beck",
              "price": 38.50
            }
            """;
        mockMvc.perform(post("/api/library/addbook")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
               .andExpect(status().isOk())
               .andExpect(content().string(containsString("Test Driven Development")));
    }

    // Task 10 — /viewbooks
    @Test
    void testViewBooks() throws Exception {
        mockMvc.perform(get("/api/library/viewbooks"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$[0].title", notNullValue()));
    }
}
