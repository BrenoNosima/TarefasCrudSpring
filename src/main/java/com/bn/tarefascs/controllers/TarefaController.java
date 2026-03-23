package com.bn.tarefascs.controllers;

import com.bn.tarefascs.models.TarefaModel;
import com.bn.tarefascs.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<TarefaModel> salvar(@RequestBody TarefaModel tarefaModel) {
        TarefaModel request = tarefaService.criar(tarefaModel);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/tarefas/{id}").buildAndExpand(request.getId()).toUri();
        return ResponseEntity.created(uri).body(request);
    }

    @GetMapping
    public ResponseEntity<List<TarefaModel>> listar() {
        List<TarefaModel> request = tarefaService.listar();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarefaModel> procurarPorId(@PathVariable Long id) {
        TarefaModel request = tarefaService.procurarPorId(id);
        return ResponseEntity.ok().body(request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        tarefaService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
