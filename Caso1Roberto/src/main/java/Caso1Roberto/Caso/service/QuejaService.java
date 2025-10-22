/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Caso1Roberto.Caso.service;
import Caso1Roberto.Caso.domain.Queja;
import java.util.List;

public interface QuejaService {
    List<Queja> listar();
    Queja guardar(Queja q);
    void marcarTratado(Long id, boolean tratado);
}
