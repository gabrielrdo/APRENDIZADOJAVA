import java.util.Scanner;

public class ExercicioTres {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a, b, c, d, diferenca;

        System.out.print("Fale o primeiro valor: ");
        a = sc.nextInt();
        System.out.print("Fale o segundo valor: ");
        b = sc.nextInt();
        System.out.print("Fale o terceiro valor: ");
        c = sc.nextInt();
        System.out.print("Fale o quarto valor: ");
        d = sc.nextInt();

        diferenca = (a * b - c * d);
        System.out.print("Diferença:"+ diferenca);
        sc.close();
    }
}
