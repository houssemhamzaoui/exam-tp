package com.example.ExamTp.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.example.ExamTp.entity.Equipe;
import com.example.ExamTp.entity.Projet;
import com.example.ExamTp.entity.ProjetDetail;
import com.example.ExamTp.repository.EquipeRepository;
import com.example.ExamTp.repository.ProjetDetailRepository;
import com.example.ExamTp.repository.ProjetRepository;

@Service
@Transactional
public class ProjetServiceImpl implements IProjetService {

    private final ProjetRepository projetRepository;
    private final ProjetDetailRepository projetDetailRepository;
    private final EquipeRepository equipeRepository;

    public ProjetServiceImpl(
            ProjetRepository projetRepository,
            ProjetDetailRepository projetDetailRepository,
            EquipeRepository equipeRepository) {
        this.projetRepository = projetRepository;
        this.projetDetailRepository = projetDetailRepository;
        this.equipeRepository = equipeRepository;
    }

    @Override
    public Projet addProjetAndProjetDetailAndAssign(Projet projet) {
        ProjetDetail detail = projet.getProjetDetail();
        if (detail != null) {
            projet.setProjetDetail(detail);
        }
        return projetRepository.save(projet);
    }

    @Override
    public void assignProjetDetailToProjet(Long projetId, Long projetDetailId) {
        Projet projet = findProjetOrThrow(projetId);
        ProjetDetail projetDetail = findProjetDetailOrThrow(projetDetailId);
        projet.setProjetDetail(projetDetail);
        projetRepository.save(projet);
    }

    @Override
    public void assignProjetToEquipe(Long projetId, Long equipeId) {
        Projet projet = findProjetOrThrow(projetId);
        Equipe equipe = findEquipeOrThrow(equipeId);
        projet.addEquipe(equipe);
        projetRepository.save(projet);
    }

    @Override
    public Projet addProjetAndAssignProjetDetailToProjet(Projet projet, Long projetDetailId) {
        ProjetDetail projetDetail = findProjetDetailOrThrow(projetDetailId);
        projet.setProjetDetail(projetDetail);
        return projetRepository.save(projet);
    }

    @Override
    public void desaffecterProjetDetailFromProjet(Long projetId) {
        Projet projet = findProjetOrThrow(projetId);
        projet.setProjetDetail(null);
        projetRepository.save(projet);
    }

    @Override
    public void desaffecterProjetFromEquipe(Long projetId, Long equipeId) {
        Projet projet = findProjetOrThrow(projetId);
        Equipe equipe = findEquipeOrThrow(equipeId);
        projet.removeEquipe(equipe);
        projetRepository.save(projet);
    }

    private Projet findProjetOrThrow(Long projetId) {
        return projetRepository.findById(projetId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Projet with id " + projetId + " not found"));
    }

    private ProjetDetail findProjetDetailOrThrow(Long projetDetailId) {
        return projetDetailRepository.findById(projetDetailId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "ProjetDetail with id " + projetDetailId + " not found"));
    }

    private Equipe findEquipeOrThrow(Long equipeId) {
        return equipeRepository.findById(equipeId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Equipe with id " + equipeId + " not found"));
    }
}
