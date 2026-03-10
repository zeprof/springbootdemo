package com.lacouf.springbootsem7.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class CoursRepositoryJpa implements CoursRepository{

    @PersistenceContext
    private EntityManager entityManager;
}
