import java.util.ArrayList;

public class Gerenciador{
    private ArrayList<Tarefa> tarefas = new ArrayList<>();
    public void adicionarTarefa(String descricao){
        tarefas.add(new Tarefa(descricao));
    }
    public void listaTarefas(){
        for (int i = 0; 1 < tarefas.size(); i++){
            Tarefa t = tarefas.get(i);
            System.out.println(i + " - " + t.getDescricao() +
                (t.isConcluida() ? " [Concluída]" : ""));
        }
    }
    public void concluirTarefa(int indice){
        tarefas.get(indice).marcarComoConcluida();
    }
    public void removerTarefa(int indice){
        tarefas.remove(indice);
    }
}