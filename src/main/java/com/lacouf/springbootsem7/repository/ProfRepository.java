package com.lacouf.springbootsem7.repository;

import com.lacouf.springbootsem7.modele.Prof;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProfRepository extends JpaRepository<Prof, Long> {

    @Query(value = "select p from Prof p left join fetch p.cours c where p.id = :profId")
    Optional<Prof> findByIdWithCours(@Param("profId") long profId);

    Prof findByAgeBetween(int min, int max);


}
