package com.nour.library.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import com.nour.library.repository.BookRepository;
import org.springframework.ui.Model;
import com.nour.library.entity.Book;

@Controller
public class DashboardController {

    @Autowired
    private BookRepository bookRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        long totalBooks = bookRepository.count();
        int totalStock = bookRepository.findAll()
                                       .stream()
                                       .mapToInt(Book::getStock)
                                       .sum();

        List<Book> latestBooks = bookRepository.findTop5ByOrderByIdDesc();

        model.addAttribute("totalBooks", totalBooks);
        model.addAttribute("totalStock", totalStock);
        model.addAttribute("latestBooks", latestBooks);

        return "dashboard";
    }
    
}

