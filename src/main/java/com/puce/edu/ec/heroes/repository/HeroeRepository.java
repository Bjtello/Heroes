package com.puce.edu.ec.heroes.repository;

import com.puce.edu.ec.heroes.models.Heroe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HeroeRepository extends JpaRepository<Heroe, Integer> {
    List<Heroe> findBySuperpoderesNombre(String nombre);
}