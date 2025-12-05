package ca.saultcollege.csd214.csd214_f25_lab5_exercise_vladyslavandres.controllers;

import ca.saultcollege.csd214.csd214_f25_lab5_exercise_vladyslavandres.entities.BookEntity;
import ca.saultcollege.csd214.csd214_f25_lab5_exercise_vladyslavandres.repositories.BookEntityRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookEntityRepository repo;

    public BookController(BookEntityRepository repo) {
        this.repo = repo;
    }

    // LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", repo.findAll());
        return "bookList";
    }

    // SHOW CREATE FORM
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new BookEntity());
        model.addAttribute("mode", "create");
        return "bookForm";
    }

    // CREATE (SAVE NEW)
    @PostMapping
    public String create(@ModelAttribute("book") BookEntity book,
                         RedirectAttributes ra) {
        repo.save(book);
        ra.addFlashAttribute("message", "Book created.");
        return "redirect:/books";
    }

    // SHOW EDIT FORM
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id,
                               Model model,
                               RedirectAttributes ra) {
        return repo.findById(id)
                .map(book -> {
                    model.addAttribute("book", book);
                    model.addAttribute("mode", "edit");
                    return "bookForm";
                })
                .orElseGet(() -> {
                    ra.addFlashAttribute("error", "Book not found: " + id);
                    return "redirect:/books";
                });
    }

    // UPDATE (SAVE EXISTING)
    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute("book") BookEntity formBook,
                         RedirectAttributes ra) {

        return repo.findById(id)
                .map(existing -> {
                    // Copy fields from form -> existing
                    // These methods must exist in your BookEntity.
                    existing.setName(formBook.getName());
                    existing.setPrice(formBook.getPrice());
                    existing.setAuthor(formBook.getAuthor());
                    existing.setTitle(formBook.getTitle());

                    repo.save(existing);
                    ra.addFlashAttribute("message", "Book updated.");
                    return "redirect:/books";
                })
                .orElseGet(() -> {
                    ra.addFlashAttribute("error", "Book not found: " + id);
                    return "redirect:/books";
                });
    }

    // DELETE
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id,
                         RedirectAttributes ra) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            ra.addFlashAttribute("message", "Book deleted.");
        } else {
            ra.addFlashAttribute("error", "Book not found: " + id);
        }
        return "redirect:/books";
    }
}
