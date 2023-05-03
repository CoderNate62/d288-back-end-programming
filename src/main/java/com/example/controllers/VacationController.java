package com.example.controllers;

import com.example.dao.VacationRepository;
import com.example.entities.Vacation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/vacations")
public class VacationController {

    @Autowired
    private VacationRepository vacationRepository;

    @GetMapping("/")
    public List<Vacation> getAllVacations() {
        return vacationRepository.findAll();
    }

    // Other methods for handling different endpoints and actions
}