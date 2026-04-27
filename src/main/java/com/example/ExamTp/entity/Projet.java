package com.example.ExamTp.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Projet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sujet;

    @OneToOne(mappedBy = "projet", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JsonManagedReference(value = "projet-projetDetail")
    private ProjetDetail projetDetail;

    @ManyToMany
    @JoinTable(
            name = "projet_equipe",
            joinColumns = @JoinColumn(name = "projet_id"),
            inverseJoinColumns = @JoinColumn(name = "equipe_id")
    )
    @JsonManagedReference(value = "projet-equipe")
    private Set<Equipe> equipes = new HashSet<>();

    public void setProjetDetail(ProjetDetail projetDetail) {
        if (projetDetail == null) {
            if (this.projetDetail != null) {
                this.projetDetail.setProjet(null);
            }
        } else {
            projetDetail.setProjet(this);
        }
        this.projetDetail = projetDetail;
    }

    public void addEquipe(Equipe equipe) {
        this.equipes.add(equipe);
        equipe.getProjets().add(this);
    }

    public void removeEquipe(Equipe equipe) {
        this.equipes.remove(equipe);
        equipe.getProjets().remove(this);
    }
}
