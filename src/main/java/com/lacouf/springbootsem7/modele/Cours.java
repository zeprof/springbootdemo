package com.lacouf.springbootsem7.modele;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@ToString
@NoArgsConstructor
public class Cours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomCours;
    private int heures;
    private int credit;
    private String samir;

    @ManyToOne
    @JoinColumn(name = "prof_id")
    @ToString.Exclude
    private Prof prof;

    public Cours(String nomCours, Prof prof, int heures, int credit) {
        this.nomCours = nomCours;
        this.heures = heures;
        this.credit = credit;
        this.prof = prof;
    }
}
