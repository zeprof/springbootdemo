package com.lacouf.springbootsem7.repository;

import com.lacouf.springbootsem7.modele.Cours;

import java.util.Optional;

public interface CoursRepository {
    Cours save(Cours cours);

    Optional<Cours> findById(Long id);
}
