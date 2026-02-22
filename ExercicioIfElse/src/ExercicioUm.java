import java.util.Scanner;

public class ExercicioUm {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int numero;

        System.out.print("Digite o numero: ");
        numero = sc.nextInt();
        sc.close();

        if (numero >= 0){
            System.out.print("Numero positivo.");
        } else {
            System.out.print("Numero negativo.");
        }
    }
}