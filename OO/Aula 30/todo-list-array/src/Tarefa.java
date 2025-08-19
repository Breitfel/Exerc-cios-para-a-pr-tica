import java.time.LocalDate;

public class Tarefa {

  String titulo;
  String Nome;
  String Email;
  LocalDate data;
  boolean concluida;
  
  Tarefa()
  {

  }


  
  Tarefa(String titulo, LocalDate data, boolean concluida, String Nome, String Email) {
    this.titulo = titulo;
    this.data = data;
    this.concluida = concluida;
    this.Nome = Nome;
    this.Email =Email;

  }
  
  @Override
  public String toString() {
    return "Tarefa{" +
      "titulo='" + titulo + '\'' +
      ", data=" + data +
      ", concluida=" + concluida +
      '}';
  }
}
