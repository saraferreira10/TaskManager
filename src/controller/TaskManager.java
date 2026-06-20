package controller;

import model.Tarefa;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private final List<Tarefa> listaDeTarefas;

    public TaskManager() {
        this.listaDeTarefas = new ArrayList<>();
    }

    public void adicionarTarefa(Tarefa tarefa) {
        listaDeTarefas.add(tarefa);
        System.out.println("Tarefa adicionada com sucesso!");
    }

    public void listarTarefas() {
        if (listaDeTarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }

        System.out.println("\n--- LISTA DE TAREFAS ---");

        for (Tarefa t : listaDeTarefas) {
            System.out.println(t);
        }
    }

    public boolean concluirTarefa(int id) {
        Tarefa tarefa = buscarPorId(id);

        if (tarefa != null) {
            tarefa.setConcluida(true);
            return true;
        }

        return false;
    }

    public boolean removerTarefa(int id) {
        Tarefa tarefa = buscarPorId(id);

        if (tarefa != null) {
            listaDeTarefas.remove(tarefa);
            return true;
        }

        return false;
    }

    private Tarefa buscarPorId(int id) {
        for (Tarefa t : listaDeTarefas) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }
}
