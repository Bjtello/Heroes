package com.puce.edu.ec.heroes.services;

import com.puce.edu.ec.heroes.models.Heroe;
import com.puce.edu.ec.heroes.repository.HeroeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HeroeService {

    private HeroeRepository heroeRepository;

    public HeroeService(HeroeRepository heroeRepository) {
        this.heroeRepository = heroeRepository;
    }

    public List<Heroe> traerTodos() {
        return heroeRepository.findAll();
    }

    public Optional<Heroe> traerUno(int id) {
        return heroeRepository.findById(id);
    }

    public List<Heroe> buscarPorPoder(String nombre) {
        return heroeRepository.findBySuperpoderesNombre(nombre);
    }

    public Heroe guardar(Heroe heroe) {
        return heroeRepository.save(heroe);
    }

    public Heroe editar(int id, Heroe datos) {
        return heroeRepository.findById(id)
                .map(heroe -> {
                    heroe.setAlias(datos.getAlias());
                    heroe.setCiudad(datos.getCiudad());
                    heroe.setSuperpoderes(datos.getSuperpoderes());
                    return heroeRepository.save(heroe);
                })
                .orElse(null);
    }

    public boolean eliminar(int id) {
        if (heroeRepository.existsById(id)) {
            heroeRepository.deleteById(id);
            return true;
        }
        return false;
    }
}