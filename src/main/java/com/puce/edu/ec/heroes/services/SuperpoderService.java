package com.puce.edu.ec.heroes.services;

import com.puce.edu.ec.heroes.models.Superpoder;
import com.puce.edu.ec.heroes.repository.SuperpoderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SuperpoderService {

    private SuperpoderRepository superpoderRepository;

    public SuperpoderService(SuperpoderRepository superpoderRepository) {
        this.superpoderRepository = superpoderRepository;
    }

    public List<Superpoder> traerTodos() {
        return superpoderRepository.findAll();
    }

    public Optional<Superpoder> traerUno(int id) {
        return superpoderRepository.findById(id);
    }

    public List<Superpoder> traerPorIds(List<Integer> ids) {
        return superpoderRepository.findAllById(ids);
    }

    public Superpoder guardar(Superpoder superpoder) {
        return superpoderRepository.save(superpoder);
    }

    public boolean eliminar(int id) {
        if (superpoderRepository.existsById(id)) {
            superpoderRepository.deleteById(id);
            return true;
        }
        return false;
    }
}