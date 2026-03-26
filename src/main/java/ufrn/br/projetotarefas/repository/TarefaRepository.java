package ufrn.br.projetotarefas.repository;

import ufrn.br.projetotarefas.domain.Tarefa;

import java.util.ArrayList;
import java.util.List;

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
