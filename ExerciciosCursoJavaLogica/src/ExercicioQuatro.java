import java.util.Locale;
import java.util.Scanner;

public class ExercicioQuatro {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int numero, horas;
        double salario, valorPorHora;

        System.out.print("Numero do funcionário: ");
        numero = sc.nextInt();
        System.out.print("Horas Trabalhadas: ");
        horas = sc.nextInt();
        System.out.print("Valor por hora trabalhada: ");
        valorPorHora = sc.nextDouble();

        salario = horas * valorPorHora;
        System.out.println("Numero = " + numero);
        System.out.printf("Salrio = R$ %.2f", salario);
        sc.close();

    }
}
