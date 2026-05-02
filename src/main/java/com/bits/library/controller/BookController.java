package com.bits.library.controller;

import com.bits.library.entity.Author;
import com.bits.library.entity.Book;
import com.bits.library.exception.ResourceNotFoundException;
import com.bits.library.service.AuthorService;
import com.bits.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    /** Catalog view — inner join result (book + author details). */
    @GetMapping("/catalog")
    public String catalog(Model model) {
        model.addAttribute("bookAuthorList", bookService.findAllBooksWithAuthorDetails());
        return "books/catalog";
    }

    /** List all books (plain). */
    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookService.findAll());
        return "books/list";
    }

    /** Show form to add a new book. */
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("formTitle", "Add New Book");
        return "books/form";
    }

    /** Handle new-book form submission. */
    @PostMapping
    public String create(@Valid @ModelAttribute("book") Book book,
                         BindingResult result,
                         @RequestParam(value = "authorId", required = false) Long authorId,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (authorId == null) {
            result.rejectValue("author", "required", "Please select an author");
        }
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formTitle", "Add New Book");
            model.addAttribute("selectedAuthorId", authorId);
            return "books/form";
        }
        try {
            Author author = authorService.findById(authorId);
            book.setAuthor(author);
            bookService.save(book);
            redirectAttributes.addFlashAttribute("successMessage", "Book added successfully!");
        } catch (DataIntegrityViolationException | ResourceNotFoundException ex) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formTitle", "Add New Book");
            model.addAttribute("selectedAuthorId", authorId);
            model.addAttribute("errorMessage", ex.getMessage());
            return "books/form";
        }
        return "redirect:/books/catalog";
    }

    /** Show form to edit an existing book. */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttributes) {
        try {
            Book book = bookService.findById(id);
            model.addAttribute("book", book);
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formTitle", "Edit Book");
            model.addAttribute("selectedAuthorId", book.getAuthor().getId());
        } catch (ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/books/catalog";
        }
        return "books/form";
    }

    /** Handle update form submission. */
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("book") Book book,
                         BindingResult result,
                         @RequestParam(value = "authorId", required = false) Long authorId,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (authorId == null) {
            result.rejectValue("author", "required", "Please select an author");
        }
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formTitle", "Edit Book");
            model.addAttribute("selectedAuthorId", authorId);
            return "books/form";
        }
        try {
            Author author = authorService.findById(authorId);
            book.setAuthor(author);
            bookService.update(id, book);
            redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully!");
        } catch (DataIntegrityViolationException | ResourceNotFoundException ex) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("formTitle", "Edit Book");
            model.addAttribute("selectedAuthorId", authorId);
            model.addAttribute("errorMessage", ex.getMessage());
            return "books/form";
        }
        return "redirect:/books/catalog";
    }
}
