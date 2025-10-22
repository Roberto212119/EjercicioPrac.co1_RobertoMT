/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Caso1Roberto.Caso.service;
import Caso1Roberto.Caso.domain.Queja;
import Caso1Roberto.Caso.repository.QuejaRepository;
import Caso1Roberto.Caso.service.QuejaService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuejaServiceImpl implements QuejaService {

    private final QuejaRepository repo;

    public QuejaServiceImpl(QuejaRepository repo) {
        this.repo = repo;
    }

    @Override public List<Queja> listar(){ return repo.findAll(); }
    @Override public Queja guardar(Queja q){ return repo.save(q); }
    @Override public void marcarTratado(Long id, boolean tratado){
        repo.findById(id).ifPresent(q -> { q.setTratado(tratado); repo.save(q); });
    }
}
