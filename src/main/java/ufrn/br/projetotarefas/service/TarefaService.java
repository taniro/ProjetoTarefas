package ufrn.br.projetotarefas.service;

import ufrn.br.projetotarefas.domain.Tarefa;
import ufrn.br.projetotarefas.repository.TarefaRepository;

import java.util.List;

public class TarefaService {

    private final TarefaRepository repository = new TarefaRepository();

    public void criar(String texto){
        //Validar regra de negócio
        if (texto == null || texto.isBlank()){
            throw new  IllegalArgumentException("A tarefa precisa de um texto");
        }

        repository.salvar(new Tarefa(texto));
    }

    public List<Tarefa> listar(){
        return repository.buscarTodas();
    }


}
