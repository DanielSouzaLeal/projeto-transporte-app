package com.senai.transporte.repository;
import java.util.List;
import com.senai.transporte.model.entity.Motorista;

// Define o contrato de domínio
public interface MotoristaRepository {
    void salvar(Motorista motorista); // Create
    List<Motorista> buscarTodos(); // Read
    Motorista buscarPorId(int idMotorista); // Read by ID - Update
    void atualizar(Motorista motorista); // Update
    void deletar(int idMotorista); // Delete
}
