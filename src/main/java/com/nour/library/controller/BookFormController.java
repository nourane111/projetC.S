package com.nour.library.controller;
import com.nour.library.entity.Book;
import com.nour.library.repository.BookRepository;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class BookFormController {
	private final BookRepository repository;
    public BookFormController(BookRepository repository) {
        this.repository = repository;
    }
    @GetMapping("/books/new")
    public String showForm(Model model) {
        model.addAttribute("book", new Book());
        return "book-form";
    }

    @PostMapping("/books/save")
    public String saveBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        repository.save(book);
        redirectAttributes.addFlashAttribute("successMessage", "Livre ajouté avec succès !");
        return "redirect:/books/list";
    }

    @GetMapping("/books/list")
    public String listBooks(Model model) {
        model.addAttribute("books", repository.findAll());
        return "book-list";
    }
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        repository.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Livre supprimé avec succès !");
        return "redirect:/books/list";
    }
    @GetMapping("/books/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Livre introuvable"));
        model.addAttribute("book", book);
        return "book-form"; // réutilise le même formulaire
    }

    @PostMapping("/books/update")
    public String updateBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        repository.save(book);
        redirectAttributes.addFlashAttribute("successMessage", "Livre modifié avec succès !");
        return "redirect:/books/list";
    }
    @GetMapping("/books/search")
    public String searchBooks(@RequestParam String keyword, Model model) {
        List<Book> results = repository.findByTitleContainingIgnoreCase(keyword);
        model.addAttribute("books", results);
        return "book-list";
    }
    @Controller
    public class LoginController {

        @GetMapping("/login")
        public String login() {
            return "login"; // correspond à templates/login.html
        }
    }



  

    

}






