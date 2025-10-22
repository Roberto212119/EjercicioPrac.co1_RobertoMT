/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Caso1Roberto.Caso.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    @GetMapping({"/", "/inicio"})
    public String inicio(Model model){
        model.addAttribute("nuevoTitulo", "El infinito en un junco");
        model.addAttribute("nuevoAutor", "Irene Vallejo");
        model.addAttribute("nuevoDescripcion", "Ensayo sobre la invención de los libros.");
        model.addAttribute("videoUrl", "https://www.youtube.com/embed/vQ3O8vzsXeg?si=kW_59QSvQd4G0oYF");
        return "index";
    }
}
