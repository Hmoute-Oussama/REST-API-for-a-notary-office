package com.notary.service;

import com.notary.domain.ActeNotarie;
import com.notary.repository.ActeNotarieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActeNotarieService {

    private final ActeNotarieRepository acteNotarieRepository;

    @Autowired
    public ActeNotarieService(ActeNotarieRepository acteNotarieRepository) {
        this.acteNotarieRepository = acteNotarieRepository;
    }

    @com.notary.annotation.LogExecution
    public ActeNotarie createActe(ActeNotarie acte) {
        return acteNotarieRepository.save(acte);
    }

    public List<ActeNotarie> getAllActes() {
        return acteNotarieRepository.findAll();
    }

    public Optional<ActeNotarie> getActeById(Long id) {
        return acteNotarieRepository.findById(id);
    }
}
