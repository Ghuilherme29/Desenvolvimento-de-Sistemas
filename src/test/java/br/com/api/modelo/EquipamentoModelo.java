package br.com.api.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;




@Entity
@Table(name = "equipamentos")
@Getter
@Setter

public class EquipamentoModelo {
    
    @Id
    @GeneratedValue (strategy = GenerationType.AUTO)
    private long codigo;
    private String nome;
    private String marca;
    private String modelo;
    private String status;

}
