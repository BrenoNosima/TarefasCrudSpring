package com.bn.tarefascs.service;

import com.bn.tarefascs.models.TarefaModel;
import com.bn.tarefascs.repositories.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {
    @Autowired
    private TarefaRepository tarefaRepository;

    public TarefaModel criar(TarefaModel tarefaModel) {
        return tarefaRepository.save(tarefaModel);
    }

    public List<TarefaModel> listar() {
        return tarefaRepository.findAll();
    }

    public TarefaModel procurarPorId(Long id) {
        return tarefaRepository.findById(id).get();
    }

    public void deletar(Long id) {
        tarefaRepository.deleteById(id);
    }
}
