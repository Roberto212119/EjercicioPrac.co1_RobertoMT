/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Caso1Roberto.Caso.service;
import Caso1Roberto.Caso.domain.Categoria;
import Caso1Roberto.Caso.repository.CategoriaRepository;
import Caso1Roberto.Caso.service.CategoriaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository repo;

    public CategoriaServiceImpl(CategoriaRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Categoria> listar() { return repo.findAll(); }

    @Override
    public Optional<Categoria> buscarPorId(Long id) { return repo.findById(id); }

    @Override
    public Categoria guardar(Categoria c) { return repo.save(c); }

    @Override
    public void eliminar(Long id) { repo.deleteById(id); }
}
