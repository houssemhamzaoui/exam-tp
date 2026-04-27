package com.example.ExamTp.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Equipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @Enumerated(EnumType.STRING)
    private Domaine domaine;

    @ManyToMany(mappedBy = "equipes")
    @JsonBackReference(value = "projet-equipe")
    private Set<Projet> projets = new HashSet<>();

    public void addProjet(Projet projet) {
        this.projets.add(projet);
        projet.getEquipes().add(this);
    }

    public void removeProjet(Projet projet) {
        this.projets.remove(projet);
        projet.getEquipes().remove(this);
    }
}
