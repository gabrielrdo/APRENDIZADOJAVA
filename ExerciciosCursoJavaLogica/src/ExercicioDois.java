import java.util.Scanner;

public class ExercicioDois {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double raio;

        System.out.println("Digite o valor do raio do circulo:");
        raio = sc.nextDouble();

        double resultado = 3.14159 * raio * raio;
        System.out.printf("%.4f", resultado);




        sc.close();
    }
}
