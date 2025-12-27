package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fine")  
public class FineController {

    @GetMapping("/{id}")
    public String getFineById(@PathVariable Long id) {
        return "Fine with id " + id;
    }
}