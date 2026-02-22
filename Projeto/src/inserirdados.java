import java.util.Scanner;

public class inserirdados {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual é seu Nome?");
        String nome = scanner.nextLine();
        System.out.println("Olá "+ nome + " Bem-vindo,para começar me informe o ano que você nasceu:");

        int anoDeNascimento = scanner.nextInt();
        int estiemativaDeIdade =  2025 - anoDeNascimento;
        int estimativaDeIdade2 = 2026 - anoDeNascimento;

        System.out.println("Estimamos que você tenha entre: "+ estiemativaDeIdade + " ou " + estimativaDeIdade2 );

        System.out.println("Se vocé tem essa idade Digite OK se nao digite Não:");
        String respostaIdade = scanner.nextLine();


    }
}

