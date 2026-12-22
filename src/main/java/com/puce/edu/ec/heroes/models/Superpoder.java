package com.puce.edu.ec.heroes.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Superpoder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private int nivel;

    public Superpoder() {
    }

    public Superpoder(String nombre, int nivel) {
        this.nombre = nombre;
        this.nivel = nivel;
    }
}