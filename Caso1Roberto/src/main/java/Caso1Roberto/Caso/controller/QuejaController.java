/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Caso1Roberto.Caso.controller;

import Caso1Roberto.Caso.domain.Queja;
import Caso1Roberto.Caso.service.QuejaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/quejas")
public class QuejaController {

    private final QuejaService quejaService;

    public QuejaController(QuejaService quejaService) {
        this.quejaService = quejaService;
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("queja", new Queja());
        return "Quejas/form";
    }

    @PostMapping
    public String guardar(@ModelAttribute("queja") Queja queja) {
        quejaService.guardar(queja);
        return "redirect:/quejas/lista";
    }

    @GetMapping("/lista")
    public String lista(Model model) {
        model.addAttribute("quejas", quejaService.listar());
        return "Quejas/lista";
    }

    @PostMapping("/{id}/tratado")
    public String marcar(@PathVariable Long id, @RequestParam boolean valor) {
        quejaService.marcarTratado(id, valor);
        return "redirect:/quejas/lista";
    }
}
