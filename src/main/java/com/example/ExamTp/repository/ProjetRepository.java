package com.example.ExamTp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ExamTp.entity.Projet;

public interface ProjetRepository extends JpaRepository<Projet, Long> {
}
