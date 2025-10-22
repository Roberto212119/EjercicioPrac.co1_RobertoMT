/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package Caso1Roberto.Caso.controller;


import Caso1Roberto.Caso.domain.Categoria;
import Caso1Roberto.Caso.service.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) { this.service = service; }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("categorias", service.listar());
        return "Categorias/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("categoria", new Categoria());
        return "Categorias/form";
    }

    @PostMapping
    public String guardar(@ModelAttribute("categoria") Categoria categoria){
        service.guardar(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model){
        model.addAttribute("categoria", service.buscarPorId(id).orElseThrow());
        return "Categorias/form";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id){
        service.eliminar(id);
        return "redirect:/categorias";
    }
}
