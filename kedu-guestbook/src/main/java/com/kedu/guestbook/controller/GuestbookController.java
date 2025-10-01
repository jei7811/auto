package com.kedu.guestbook.controller;

import com.kedu.guestbook.model.Entry;
import com.kedu.guestbook.repo.EntryRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class GuestbookController {

    private final EntryRepository repo;

    public GuestbookController(EntryRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("entries", repo.findAll());
        model.addAttribute("entry", new Entry());
        return "index";
    }

    @PostMapping("/entries")
    public String addEntry(@ModelAttribute("entry") @Valid Entry entry,
                           BindingResult result,
                           RedirectAttributes ra) {
        if (result.hasErrors()) {
            ra.addFlashAttribute("org.springframework.validation.BindingResult.entry", result);
            ra.addFlashAttribute("entry", entry);
            return "redirect:/";
        }
        repo.save(entry);
        ra.addFlashAttribute("message", "Signed!");
        return "redirect:/";
    }

    @PostMapping("/entries/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        repo.deleteById(id);
        ra.addFlashAttribute("message", "Deleted.");
        return "redirect:/";
    }
}
