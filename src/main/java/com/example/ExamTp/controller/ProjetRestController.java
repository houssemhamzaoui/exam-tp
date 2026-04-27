package com.example.ExamTp.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ExamTp.entity.Projet;
import com.example.ExamTp.service.IProjetService;

@RestController
@RequestMapping("/projet")
public class ProjetRestController {

    private final IProjetService projetService;

    public ProjetRestController(IProjetService projetService) {
        this.projetService = projetService;
    }

    @PostMapping("/ajouter-projet-et-projet-detail")
    public Projet addProjetAndProjetDetail(@RequestBody Projet projet) {
        return projetService.addProjetAndProjetDetailAndAssign(projet);
    }

    @PutMapping({
            "/affecter-projet-a-projet-details/{projet-id}/{projet-details-id}",
            "/affecter-projet-detail-a-projet/{projet-id}/{projet-details-id}"
    })
    public void affecterProjetAProjetDetail(
            @PathVariable("projet-id") Long projetId,
            @PathVariable("projet-details-id") Long projetDetailsId) {
        projetService.assignProjetDetailToProjet(projetId, projetDetailsId);
    }

    @PutMapping("/affecter-projet-equipe/{projet-id}/{equipe-id}")
    public void affecterProjetAEquipe(
            @PathVariable("projet-id") Long projetId,
            @PathVariable("equipe-id") Long equipeId) {
        projetService.assignProjetToEquipe(projetId, equipeId);
    }

    @PostMapping({
            "/ajouter-projet-et-affecter-projet-detail/{projet-detail-id}",
            "/affecter-projet-detail/{projet-detail-id}"
    })
    public Projet ajouterProjetEtAffecterProjetDetail(
            @RequestBody Projet projet,
            @PathVariable("projet-detail-id") Long projetDetailId) {
        return projetService.addProjetAndAssignProjetDetailToProjet(projet, projetDetailId);
    }

    @PutMapping("/desaffecter-projet-detail/{projet-id}")
    public void desaffecterProjetDetail(@PathVariable("projet-id") Long projetId) {
        projetService.desaffecterProjetDetailFromProjet(projetId);
    }

    @PutMapping("/desaffecter-projet-de-equipe/{projet-id}/{equipe-id}")
    public void desaffecterProjetDeEquipe(
            @PathVariable("projet-id") Long projetId,
            @PathVariable("equipe-id") Long equipeId) {
        projetService.desaffecterProjetFromEquipe(projetId, equipeId);
    }
}
