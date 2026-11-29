package com.example.portailcnss.service;

import com.example.portailcnss.dao.DeclarationCotisationDao;
import com.example.portailcnss.entity.DeclarationCotisation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeclarationCotisationServiceImpl implements DeclarationCotisationService {

    private final DeclarationCotisationDao dao;

    public DeclarationCotisationServiceImpl(DeclarationCotisationDao dao) {
        this.dao = dao;
    }

    @Override
    public DeclarationCotisation save(DeclarationCotisation declaration) {
        return dao.save(declaration);
    }

    @Override
    public List<DeclarationCotisation> findAll() {
        return dao.findAll();
    }

    @Override
    public DeclarationCotisation findById(Long id) {
        return dao.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        dao.deleteById(id);
    }
}