package com.puce.edu.ec.heroes.controllers;

import com.puce.edu.ec.heroes.models.Heroe;
import com.puce.edu.ec.heroes.services.HeroeService;
import com.puce.edu.ec.heroes.services.SuperpoderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/heroes")
public class HeroeVistaController {

    private HeroeService heroeService;
    private SuperpoderService superpoderService;

    public HeroeVistaController(HeroeService heroeService, SuperpoderService superpoderService) {
        this.heroeService = heroeService;
        this.superpoderService = superpoderService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("heroes", heroeService.traerTodos());
        model.addAttribute("titulo", "Héroes");
        return "heroes/lista";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam(required = false, defaultValue = "") String nombre, Model model) {
        if (nombre.isBlank()) {
            model.addAttribute("heroes", heroeService.traerTodos());
            model.addAttribute("titulo", "Héroes");
        } else {
            model.addAttribute("heroes", heroeService.buscarPorPoder(nombre.trim()));
            model.addAttribute("titulo", "Héroes con el poder: " + nombre.trim());
        }
        return "heroes/lista";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable int id, Model model) {
        return heroeService.traerUno(id)
                .map(heroe -> {
                    model.addAttribute("heroe", heroe);
                    return "heroes/detalle";
                })
                .orElse("redirect:/heroes");
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("heroe", new Heroe());
        model.addAttribute("superpoderes", superpoderService.traerTodos());
        return "heroes/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        return heroeService.traerUno(id)
                .map(heroe -> {
                    model.addAttribute("heroe", heroe);
                    model.addAttribute("superpoderes", superpoderService.traerTodos());
                    return "heroes/formulario";
                })
                .orElse("redirect:/heroes");
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Heroe heroe,
                          @RequestParam(name = "superpoderIds", required = false) List<Integer> superpoderIds) {
        if (superpoderIds != null && !superpoderIds.isEmpty()) {
            heroe.setSuperpoderes(superpoderService.traerPorIds(superpoderIds));
        } else {
            heroe.setSuperpoderes(new ArrayList<>());
        }
        heroeService.guardar(heroe);
        return "redirect:/heroes";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        heroeService.eliminar(id);
        return "redirect:/heroes";
    }
}