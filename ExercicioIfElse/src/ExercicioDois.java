import java.util.Scanner;

// 16 % 2 == 0

public class ExercicioDois {
    public static void main(){

        Scanner sc = new Scanner(System.in);

        int resposta;

        System.out.print("Digite o Numero: ");
        resposta = sc.nextInt();
        sc.close();

        if (resposta % 2 == 0){
            System.out.print("Esse numero é par");
        } else {
            System.out.print("Esse numero é ímpar");
        }

    }
}
