package com.example.ExamTp.service;

import com.example.ExamTp.entity.Projet;

public interface IProjetService {

    Projet addProjetAndProjetDetailAndAssign(Projet projet);

    void assignProjetDetailToProjet(Long projetId, Long projetDetailId);

    void assignProjetToEquipe(Long projetId, Long equipeId);

    Projet addProjetAndAssignProjetDetailToProjet(Projet projet, Long projetDetailId);

    void desaffecterProjetDetailFromProjet(Long projetId);

    void desaffecterProjetFromEquipe(Long projetId, Long equipeId);
}
