package com.example.dao;

import com.example.entities.Excursion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

@Repository
@CrossOrigin(origins = "*", allowedHeaders = "*")
public interface ExcursionRepository extends JpaRepository<Excursion, Long> {
}