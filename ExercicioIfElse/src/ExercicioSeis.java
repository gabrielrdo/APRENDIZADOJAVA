import java.util.Scanner;

public class ExercicioSeis {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);



        System.out.print("Digite o valor: ");
        double valor = sc.nextDouble();
        sc.close();

        if (valor >= 0 && valor <=25 ) {
            System.out.print("Intervalor [0,25] ");
        } else if (valor >= 25 && valor <=50) {
            System.out.print("Intervalo [25,50] ");
        } else if (valor >= 50 && valor <= 75) {
            System.out.print("Intervalo [50,75] ");
        } else if (valor >= 75 && valor <= 100) {
            System.out.print("Intervalo [75,100] ");
        } else{
            System.out.print("Fora de intervalo. ");
        }

       }
    }

