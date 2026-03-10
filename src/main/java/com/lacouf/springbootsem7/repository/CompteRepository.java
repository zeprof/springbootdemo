package com.lacouf.springbootsem7.repository;


import com.lacouf.springbootsem7.modele.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
}
