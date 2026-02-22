import java.util.Scanner;

public class ExercicioCinco {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String produto1, produto2;
        int quantidade1, quantidade2;
        double valor1, valor2;

        System.out.print("Me diga o produto: ");
        produto1 = sc.next();
        System.out.print("Quantidade que deseja: ");
        quantidade1 = sc.nextInt();
        System.out.print("Valor unitário do produto: ");
        valor1 = sc.nextDouble();

        System.out.print("Me diga o produto: ");
        produto2 = sc.next();
        System.out.print("Quantidade que deseja: ");
        quantidade2 = sc.nextInt();
        System.out.print("Valor do produto: ");
        valor2 = sc.nextDouble();

        double valorTotal1 = valor1 * quantidade1, valorTotal2 = valor2 * quantidade2 , valortotal = valorTotal1+ valorTotal2;


        System.out.print("VALOR TOTAL A PAGAR: " + valortotal);
        sc.close();
    }
}
