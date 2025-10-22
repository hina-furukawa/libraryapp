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

	// 貸出
    @PostMapping("/checkout/{id}")
    public String checkoutBook(@PathVariable Long id) {
        Book book = repo.findById(id).orElse(null);
        if (book != null && "貸出可".equals(book.getStatus())) {
            book.setStatus("貸出中");
            repo.save(book);
        }
        return "redirect:/";
    }

    // 返却S
    @PostMapping("/return/{id}")
    public String returnBook(@PathVariable Long id) {
        Book book = repo.findById(id).orElse(null);
        if (book != null && "貸出中".equals(book.getStatus())) {
            book.setStatus("貸出可");
            repo.save(book);
        }
        return "redirect:/";
    }

	// 削除
	@PostMapping("/delete/{id}")
	public String deleteBook(@PathVariable Long id) {
    	Book book = repo.findById(id).orElse(null);
    	if (book != null) {
        	repo.delete(book);
    	}
    	return "redirect:/";
}


 }
