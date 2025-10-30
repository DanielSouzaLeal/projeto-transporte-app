package com.senai.transporte.controller;

import java.util.List;
import com.senai.transporte.model.entity.Motorista; // Importa a classe Motorista (entidade que representa um motorista)
import com.senai.transporte.service.MotoristaService;

// Importa a classe Motorista (entidade que representa um motorista - intermediação entre view e service)
public class MotoristaController {

    private final MotoristaService service = new MotoristaService();

    public void salvar(String nome, String cpf) {
        service.salvarMotorista(nome, cpf); 
    }

    public List<Motorista> listarTodos() {
        return service.buscarTodos();
    }
}