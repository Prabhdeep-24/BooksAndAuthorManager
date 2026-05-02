package com.bits.library.controller;

import com.bits.library.entity.Author;
import com.bits.library.exception.ResourceNotFoundException;
import com.bits.library.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    /** List all authors. */
    @GetMapping
    public String list(Model model) {
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("authorsWithBooks", authorService.findAuthorsWithBooks());
        return "authors/list";
    }

    /** Show form to add a new author. */
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("formTitle", "Add New Author");
        return "authors/form";
    }

    /** Handle new-author form submission. */
    @PostMapping
    public String create(@Valid @ModelAttribute("author") Author author,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("formTitle", "Add New Author");
            return "authors/form";
        }
        try {
            authorService.save(author);
            redirectAttributes.addFlashAttribute("successMessage", "Author added successfully!");
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("formTitle", "Add New Author");
            model.addAttribute("errorMessage", ex.getMessage());
            return "authors/form";
        }
        return "redirect:/authors";
    }

    /** Show form to edit an existing author. */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttributes) {
        try {
            model.addAttribute("author", authorService.findById(id));
            model.addAttribute("formTitle", "Edit Author");
        } catch (ResourceNotFoundException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/authors";
        }
        return "authors/form";
    }

    /** Handle update form submission. */
    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("author") Author author,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("formTitle", "Edit Author");
            return "authors/form";
        }
        try {
            authorService.update(id, author);
            redirectAttributes.addFlashAttribute("successMessage", "Author updated successfully!");
        } catch (DataIntegrityViolationException | ResourceNotFoundException ex) {
            model.addAttribute("formTitle", "Edit Author");
            model.addAttribute("errorMessage", ex.getMessage());
            return "authors/form";
        }
        return "redirect:/authors";
    }
}
