package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrow") 
public class BorrowController {

    @GetMapping("/{id}")
    public String getBorrowById(@PathVariable Long id) {
        return "Borrow record with id " + id;
    }
}