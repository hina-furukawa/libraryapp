 package com.example.libraryapp;

 import org.springframework.stereotype.Controller;
 import org.springframework.ui.Model;
 import org.springframework.web.bind.annotation.*;

 @Controller
 public class BookController {

     private final BookRepository repo;

     public BookController(BookRepository repo) {
         this.repo = repo;
     }

     @GetMapping("/")
     public String index(Model model) {
         model.addAttribute("books", repo.findAll());
         return "index";
     }

     @PostMapping("/add")
     public String addBook(@RequestParam String title, @RequestParam String author) {
         Book book = new Book();
         book.setTitle(title);
         book.setAuthor(author);
         book.setStatus("貸出可");
         repo.save(book);
         return "redirect:/";
     }

     @GetMapping("/toggle/{id}")
     public String toggleStatus(@PathVariable Long id) {
         Book book = repo.findById(id).orElse(null);
         if (book != null) {
             if (book.getStatus().equals("貸出可")) {
                 book.setStatus("貸出中");
             } else {
                 book.setStatus("貸出可");
             }
             repo.save(book);
         }
         return "redirect:/";
     }
 }
