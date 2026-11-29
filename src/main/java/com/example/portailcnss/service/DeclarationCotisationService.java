package com.example.portailcnss.service;

import com.example.portailcnss.entity.DeclarationCotisation;

import java.util.List;

public interface DeclarationCotisationService {

    DeclarationCotisation save(DeclarationCotisation declaration);

    List<DeclarationCotisation> findAll();

    DeclarationCotisation findById(Long id);

    void deleteById(Long id);
}