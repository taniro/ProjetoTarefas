package ufrn.br.projetotarefas.domain;

import java.util.concurrent.atomic.AtomicLong;

public class Tarefa {
    Long id;
    String texto;
    private static final AtomicLong uniqueCounter = new AtomicLong(0);

    public Tarefa(String texto){
        this.texto = texto;
        this.id = uniqueCounter.getAndIncrement();
    }

    public Long getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }
}
