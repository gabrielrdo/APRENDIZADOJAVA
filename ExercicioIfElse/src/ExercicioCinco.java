import java.util.Scanner;

public class ExercicioCinco {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        double preco, codigo,quantidade, cachorroQuente, XSalada, XBacon, torradaSimples, refrigerante;
        double valor1, valor2, valor3, valor4, valor5;

        cachorroQuente = 4.00;
        XSalada = 4.50;
        XBacon = 5.00;
        torradaSimples = 2.00;
        refrigerante = 1.50;

        System.out.print("---------------------------------------------------\n");
        System.out.println("CÓDIGO        ESPECIFICAÇÃO        PREÇO");
        System.out.println("1             Cachorro quente      R$4.00");
        System.out.println("2             X-Salada             R$4.50");
        System.out.println("3             X-Bacon              R$5.00");
        System.out.println("4             Torrada Simples      R$2.00");
        System.out.println("5             Refrigerante         R$1.50");
        System.out.print("---------------------------------------------------");


        System.out.print("\nCódigo do item: ");
        codigo = sc.nextInt();
        System.out.print("Quantidade desejada: ");
        quantidade = sc.nextInt();
        sc.close();

        valor1 = quantidade * cachorroQuente;
        valor2 = quantidade * XSalada;
        valor3 = quantidade * XBacon;
        valor4 = quantidade * torradaSimples;
        valor5 = quantidade * refrigerante;

        if (codigo == 1){
            System.out.printf("VALOR TOTAL: R$ %.2f", valor1);
        } else if (codigo ==2){
            System.out.printf("VALOR TOTAL: R$ %.2f", valor2);
        } else if (codigo == 3){
            System.out.printf("VALOR TOTAL: R$ %.2f", valor3);
        } else if (codigo ==4){
            System.out.printf("VALOR TOTAL: R$ %.2f", valor4);
        } else if (codigo == 5){
            System.out.printf("VALOR TOTAL: R$ %.2f", valor5);
        }


    }
}
