import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        String tipoUm = "MEDIA";
        String tipoDois = "NORMAL";
        System.out.println("Digite o modo que você deseja, Media ou normal: ");
        String tipo = scanner.next();

        String tipoo = tipo.toUpperCase();


        if (tipoo.equals(tipoUm)){
            System.out.println("Coloque o primeiro numero:");
            double numero = scanner.nextDouble();
            System.out.println("Coloque o segundo valor:");
            double numeroDois = scanner.nextDouble();

            double resultadoMedia = (numero + numeroDois);
            System.out.println("Média:" + (resultadoMedia / 2 ));

        }
        



        System.out.println("Coloque o primeiro valor:");
        int valorUm = scanner.nextInt();
        System.out.println("Coloque o segundo valor:");
        int valorDois = scanner.nextInt();
        System.out.println("Escolha a operaçao + - % *:");
        String operacao = scanner.next();

        if (operacao.equals("+")){
            System.out.println("Resultado: " + (valorUm + valorDois));
        }
        else if (operacao.equals("-")){
            System.out.println("Resultado:" + (valorUm - valorDois));
        }
        else if (operacao.equals("*")){
            System.out.println("Resultado:" + (valorUm * valorDois));
        }
        else if (operacao.equals("%")){
            System.out.println("Resultado:" + (valorUm % valorDois));
        }

        scanner.close();


    }
}
