public class Aplicação
{
    public static void main(String[] args)
    {
        String[] todolist = new String[5];
        String[] todolist1 = new String[5];

        todolist[0] = "fazer o café";
        todolist1[0] = "23072025";

        todolist[1] = "ir na academia";
        todolist1[1] = "10052025";

        todolist[2] = "fazer o almoço";
        todolist1[2] = "02032025";

        todolist[3] = "estudar java";
        todolist1[3] = "10022025";

        todolist[4] = "buscar as crianças";
        todolist1[4] = "25062025";

        for (int i = 0; i < todolist.length; i++)
        {
            System.out.println("Tarefa: " + todolist[i] + " | Data: " + todolist1[i]);
        }
    }
}





