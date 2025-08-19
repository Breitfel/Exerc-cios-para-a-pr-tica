public class Atleta
{
    public static void main(String[] args)
    {
        int nota1 = 5;
        int nota2 = 10;
        int nota_trabalho = 4;

        float resultado = calcularMediaFinal (nota1, nota2, nota_trabalho);
        System.out.println("O resultado é: " + resultado);
    }

    public static float calcularMediaFinal (int nota1, int nota2, int nota_trabalho)
    {
        float media = (nota1 + nota2 + nota_trabalho) / 3f;
        return media;
    }
}
