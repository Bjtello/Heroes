package com.puce.edu.ec.heroes.controllers;

import com.puce.edu.ec.heroes.models.Superpoder;
import com.puce.edu.ec.heroes.services.SuperpoderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/superpoderes")
public class SuperpoderVistaController {

    private SuperpoderService superpoderService;

    public SuperpoderVistaController(SuperpoderService superpoderService) {
        this.superpoderService = superpoderService;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("superpoderes", superpoderService.traerTodos());
        return "superpoderes/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("superpoder", new Superpoder());
        return "superpoderes/formulario";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        return superpoderService.traerUno(id)
                .map(sp -> {
                    model.addAttribute("superpoder", sp);
                    return "superpoderes/formulario";
                })
                .orElse("redirect:/superpoderes");
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Superpoder superpoder) {
        superpoderService.guardar(superpoder);
        return "redirect:/superpoderes";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        superpoderService.eliminar(id);
        return "redirect:/superpoderes";
    }
}