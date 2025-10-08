package dw.tarefas_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import dw.tarefas_api.model.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{
    List<Tarefa> findByConcluida(boolean concluida);
    List<Tarefa> findByDescricaoContaining(String descricao);
}
