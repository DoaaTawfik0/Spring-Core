package com.doaatawfik.controller;


import com.doaatawfik.entity.Anime;
import com.doaatawfik.exception.AnimeNotFoundException;
import com.doaatawfik.service.AnimeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/anime")
public class AnimeController {

    private final AnimeService service;

    public AnimeController(AnimeService service) {
        this.service = service;
    }

    @GetMapping()
    public String findAll(Model model) {
        List<Anime> animeList = service.findAll();
        model.addAttribute("animeList", animeList);
        return "anime-details";
    }

    @GetMapping("/{id}")
    public ModelAndView findById(@PathVariable("id") Long id) {
        Anime anime = service.findById(id);
        return new ModelAndView("anime-detail", "anime", anime);
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("anime", new Anime());
        return "anime-form";
    }

    @PostMapping()
    String add(@Valid @ModelAttribute Anime anime, BindingResult result) {
        if (result.hasErrors())
            return "anime-form";   // show the form again
        service.save(anime);
        return "redirect:/anime";
    }


    @ExceptionHandler(AnimeNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ModelAndView notFound() {
        return new ModelAndView("error");
    }


}
