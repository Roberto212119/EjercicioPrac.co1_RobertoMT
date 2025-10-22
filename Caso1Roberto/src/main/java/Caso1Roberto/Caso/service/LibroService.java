/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Caso1Roberto.Caso.service;
import Caso1Roberto.Caso.domain.Libro;

import java.util.List;
import java.util.Optional;

public interface LibroService {
    List<Libro> listar();
    Optional<Libro> buscarPorId(Long id);
    Libro guardar(Libro l);
    void eliminar(Long id);
}
