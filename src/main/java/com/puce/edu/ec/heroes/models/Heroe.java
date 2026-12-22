package com.puce.edu.ec.heroes.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Heroe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String alias;
    private String ciudad;

    @ManyToMany
    @JoinTable(
            name = "heroe_superpoder",
            joinColumns = @JoinColumn(name = "heroe_id"),
            inverseJoinColumns = @JoinColumn(name = "superpoder_id")
    )
    private List<Superpoder> superpoderes;

    public Heroe() {
    }

    public Heroe(String alias, String ciudad) {
        this.alias = alias;
        this.ciudad = ciudad;
    }
}