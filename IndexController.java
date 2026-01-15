package com.bd.portfolio.controller;

import com.bd.portfolio.model.ContactForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Random;

@Controller
public class IndexController {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("title", "About Me");
        prepareForm(model);
        return "index";
    }

    private void prepareForm(Model model) {
        ContactForm form = new ContactForm();
        Random random = new Random();

        int a = random.nextInt(5) + 1;
        int b = random.nextInt(5) + 1;

        form.setCaptchaExpected(a + b);

        model.addAttribute("contactForm", form);
        model.addAttribute("captchaQuestion", a + " + " + b);
    }
}

