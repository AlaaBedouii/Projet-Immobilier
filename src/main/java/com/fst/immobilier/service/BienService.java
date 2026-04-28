package com.fst.immobilier.service;


import org.springframework.stereotype.Service;

import com.fst.immobilier.entity.Bien;
import com.fst.immobilier.repository.BienRepository;

import java.util.List;

@Service
public class BienService {

    private final BienRepository repo;

    public BienService(BienRepository repo) {
        this.repo = repo;
    }

    public List<Bien> getAll() {
        return repo.findAll();
    }

    public Bien getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Bien save(Bien bien) {
        return repo.save(bien);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
    
    public List<Bien> search(String ville, Double maxPrix) {

        return repo.findAll().stream()
                .filter(b -> ville == null || b.getVille().contains(ville))
                .filter(b -> maxPrix == null || b.getPrix() <= maxPrix)
                .toList();
    }
}
