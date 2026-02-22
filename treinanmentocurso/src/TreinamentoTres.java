import java.util.Scanner;


public class TreinamentoTres {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome Completo:");
        String nome = sc.nextLine();
        System.out.print("sua idade:");
        int idade = sc.nextInt();
        System.out.print("Gênero (M/F):");
        String genero = sc.next();
        System.out.print("Altura:");
        double altura = sc.nextDouble();
        System.out.print("Peso:");
        double peso = sc.nextDouble();


        System.out.print("Seu código:");
        int codigo = sc.nextInt();
        System.out.print("Nome do Produto:");
        String produto = sc.next();
        System.out.print("Preço do produto:");
        double preco = sc.nextDouble();

        System.out.println("\n---------------------------------");
        System.out.println("RELATÓRIO DE CADASTRO:");
        System.out.printf("Nome: %s\n", nome);
        System.out.printf("Idade: %d\n", idade);
        System.out.printf("Código: %d\n", codigo);
        System.out.printf("Gênero: %s\n", genero);

        System.out.printf("Altura: %s\n",altura);
        System.out.printf("Peso: %.2f\n\n", peso);

        System.out.printf("Produto escolhido: %s\n", produto);
        System.out.printf("Preço: R$ %.2f\n\n", preco);

        System.out.println("---------------------------------");
        System.out.printf("\nResumo: \n%s tem %d anos e comprou um %s no valor de R$ %.2f ", nome, idade, produto, preco);

        double imc = peso / (altura * altura);
        if (peso < 25){
            System.out.print("\nEstá no Peso normal");
        }else {
            System.out.print("\nEstá acima do peso");
        }









    }
}
