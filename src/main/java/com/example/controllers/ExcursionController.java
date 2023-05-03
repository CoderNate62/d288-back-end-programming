package com.example.controllers;

import com.example.dao.ExcursionRepository;
import com.example.entities.Excursion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/excursions")
public class ExcursionController {

    @Autowired
    private ExcursionRepository excursionRepository;

    @GetMapping("/")
    public List<Excursion> getAllExcursions() {
        return excursionRepository.findAll();
    }

    // Other methods for handling different endpoints and actions
}
