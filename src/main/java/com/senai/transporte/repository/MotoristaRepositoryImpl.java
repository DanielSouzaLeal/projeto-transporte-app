package com.senai.transporte.repository;
import java.util.List;
import com.senai.transporte.model.entity.Motorista;
import com.senai.transporte.model.entity.dao.MotoristaDAO;

public class MotoristaRepositoryImpl implements MotoristaRepository{
    
    private final MotoristaDAO motoristaDAO = new MotoristaDAO();

    @Override
    public void salvar(Motorista motorista) {
        motoristaDAO.inserir(motorista); 
    }

    @Override
    public List<Motorista> buscarTodos() {
        return motoristaDAO.buscarTodos(); 
    }

    @Override
    public Motorista buscarPorId(int idMotorista) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorId'");
    }

    @Override
    public void atualizar(Motorista motorista) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'atualizar'");
    }

    @Override
    public void deletar(int idMotorista) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deletar'");
    }
}
