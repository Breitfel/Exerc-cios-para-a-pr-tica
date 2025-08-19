import java.time.LocalDate;
import java.util.ArrayList;

public class Aplicacao {
  
  public static void main(String[] args)
  {
    //ir à academia
    //limpar a casa
    //fazer café
    //estudar Java
    /*
    String[] todoList = new String[10];
    //adicionar cada tarefa ao array
    todoList[0] = "ir à academia";
    todoList[1] = "limpar a casa";
    todoList[2] = "fazer café";
    todoList[3] = "estudar Java";
    //laço para exibir no console (println) de todos os elementos
    for (int i=0; i < todoList.length; i++) {
      if (todoList[i] != null) {
        System.out.println(todoList[i]);
      }
    }
     */
    /*
    ArrayList todoList = new ArrayList();
    todoList.add("ir à academia");
    todoList.add("limpar a casa");
    todoList.add("fazer café");
    todoList.add("estudar Java");
    for (int i=0; i< todoList.size(); i++) {
      System.out.println(todoList.get(i));
    }
    */
    
    //TAREFA
    //Adicione para cada tarefa a data do evento e um booleano se está concluído
    ArrayList todoList = new ArrayList();
    Tarefa minhaTarefa = new Tarefa();
    minhaTarefa.titulo = "ir à academia";
    minhaTarefa.data = LocalDate.of(2025, 7,26);
    minhaTarefa.concluida = false;
    todoList.add(minhaTarefa);
//    minhaTarefa = new Tarefa();
//    minhaTarefa.titulo = "limpar a casa";
//    minhaTarefa.data = LocalDate.now();
//    minhaTarefa.concluida = true;
    minhaTarefa = new Tarefa("limpar a casa", LocalDate.now(), true);
    todoList.add(minhaTarefa);
    for (int i=0; i< todoList.size(); i++)
    {
      System.out.println(todoList.get(i));
    }
  }
  
}
