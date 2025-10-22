/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Caso1Roberto.Caso.service;
import Caso1Roberto.Caso.domain.Libro;
import Caso1Roberto.Caso.repository.LibroRepository;
import Caso1Roberto.Caso.service.LibroService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroServiceImpl implements LibroService {

    private final LibroRepository repo;

    public LibroServiceImpl(LibroRepository repo) { this.repo = repo; }

    @Override
    public List<Libro> listar() { return repo.findAll(); }

    @Override
    public Optional<Libro> buscarPorId(Long id) { return repo.findById(id); }

    @Override
    public Libro guardar(Libro l) { return repo.save(l); }

    @Override
    public void eliminar(Long id) { repo.deleteById(id); }
}