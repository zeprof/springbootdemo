package com.lacouf.springbootsem7.repository;

import com.lacouf.springbootsem7.modele.Cours;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@ConditionalOnProperty(name = "app.repository.type", havingValue = "spring-data", matchIfMissing = true)
public class CoursRepositorySpringDataAdapter implements CoursRepository {

    private final CoursSpringDataRepository repository;

    public CoursRepositorySpringDataAdapter(CoursSpringDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public Cours save(Cours cours) {
        return repository.save(cours);
    }

    @Override
    public Optional<Cours> findById(Long id) {
        return repository.findById(id);
    }

}

