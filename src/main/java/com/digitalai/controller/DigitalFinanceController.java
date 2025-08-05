package com.digitalai.controller;  // ✅ Package declaration FIRST

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.digitalai.model.FAQ;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class DigitalFinanceController {

    private List<FAQ> faqs = List.of(
        new FAQ("How to use UPI safely?", "Always verify the recipient and never share your UPI PIN."),
        new FAQ("What is digital financial fraud?", "It is unauthorized transactions or scams over digital platforms.")
    );

    @GetMapping("/ask")
public String ask(@RequestParam String question) {
    return faqs.stream()
            .filter(faq -> faq.getQuestion().equalsIgnoreCase(question.trim().replace("\"", "")))
            .map(FAQ::getAnswer)
            .findFirst()
            .orElse("Sorry, I don't have an answer to that."); 
    }

}
