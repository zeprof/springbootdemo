package com.lacouf.springbootsem7.repository;

import com.lacouf.springbootsem7.modele.Cours;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
@ConditionalOnProperty(name = "app.repository.type", havingValue = "entity-manager")
@Transactional(readOnly = true)
public class CoursRepositoryJpa implements CoursRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public Cours save(Cours cours) {
        Object id = entityManager.getEntityManagerFactory().getPersistenceUnitUtil().getIdentifier(cours);
        if (id == null) {
            entityManager.persist(cours);
            return cours;
        }
        return entityManager.merge(cours);
    }

    @Override
    public Optional<Cours> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Cours.class, id));
    }

}
