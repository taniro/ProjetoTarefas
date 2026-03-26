package ufrn.br.projetotarefas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import ufrn.br.projetotarefas.domain.Tarefa;
import ufrn.br.projetotarefas.repository.TarefaRepository;

import java.util.List;

@Service
public class TarefaService {

    private TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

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
