package br.com.api.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.api.modelo.EquipamentoModelo;

public class EquipamentosRespositorio {
    public interface EquipamentoRespositorio extends JpaRepository<EquipamentoModelo, Long> {

    }
}