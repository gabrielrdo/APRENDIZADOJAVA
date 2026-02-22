import java.util.Scanner;

public class ExercicioUm {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a,b;


        System.out.print("Primeiro valor: ");
        a = sc.nextInt();
        System.out.print("Segundo valor");
        b = sc.nextInt();
        int soma = a + b;
        System.out.println("Soma = " + soma);

        sc.close();
    }
}
