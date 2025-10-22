/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Caso1Roberto.Caso.controller;

import Caso1Roberto.Caso.domain.Libro;
import Caso1Roberto.Caso.service.CategoriaService;
import Caso1Roberto.Caso.service.LibroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/libros")
public class LibroController {

    private final LibroService libroService;
    private final CategoriaService categoriaService;

    public LibroController(LibroService libroService, CategoriaService categoriaService) {
        this.libroService = libroService;
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String listar(Model model){
        model.addAttribute("libros", libroService.listar());
        return "Libros/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("libro", new Libro());
        model.addAttribute("categorias", categoriaService.listar());
        return "Libros/form";
    }

    @PostMapping
    public String guardar(@ModelAttribute("libro") Libro libro){
        // Llega categoria.id desde el form -> rehidratar categoría real
        if (libro.getCategoria() != null && libro.getCategoria().getId() != null) {
            categoriaService.buscarPorId(libro.getCategoria().getId()).ifPresent(libro::setCategoria);
        } else {
            libro.setCategoria(null);
        }
        libroService.guardar(libro);
        return "redirect:/libros";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model){
        model.addAttribute("libro", libroService.buscarPorId(id).orElseThrow());
        model.addAttribute("categorias", categoriaService.listar());
        return "Libros/form";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id){
        libroService.eliminar(id);
        return "redirect:/libros";
    }
}
