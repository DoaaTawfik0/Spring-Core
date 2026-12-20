package com.doaatawfik.exception.advice;

import com.doaatawfik.exception.AnimeNotFoundException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class CustomControllerAdvice {

    @ExceptionHandler(AnimeNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ModelAndView notFound(AnimeNotFoundException ex,
                                 Model model) {
        model.addAttribute("status", 404);
        model.addAttribute("errorTitle", "Anime not found");
        model.addAttribute("errorMessage", ex.getLocalizedMessage());
        return new ModelAndView("error");
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ModelAndView illegalArgument(IllegalArgumentException ex,
                                        Model model) {
        model.addAttribute("status", 404);
        model.addAttribute("errorTitle", "Constraint Violation");
        model.addAttribute("errorMessage", ex.getLocalizedMessage());
        return new ModelAndView("error");
    }

    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ModelAndView constraintViolation(ConstraintViolationException ex,
                                            Model model) {
        model.addAttribute("status", 404);
        model.addAttribute("errorTitle", "Constraint Violation");
        model.addAttribute("errorMessage", ex.getLocalizedMessage());
        return new ModelAndView("error");
    }

}
