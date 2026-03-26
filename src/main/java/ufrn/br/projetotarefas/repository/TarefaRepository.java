package ufrn.br.projetotarefas.repository;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import ufrn.br.projetotarefas.domain.Tarefa;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TarefaRepository {
    private static final List<Tarefa> tarefas = new ArrayList<>();

    public Tarefa salvar(Tarefa t) {
        tarefas.add(t);
        return t;
    }
    public List<Tarefa> buscarTodas() {
        return new ArrayList<>(tarefas);
    }
}
