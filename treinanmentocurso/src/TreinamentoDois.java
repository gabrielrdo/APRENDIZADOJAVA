public class TreinamentoDois {
    public static void main(String[] args){
        String produto1 = "Smartphone";
        String produto2 = "Notebook Gamer";

        int idade = 25;
        int codigo = 4321;
        char genero = 'M';

        double preco1 = 1899.90;
        double preco2 = 4599.00;
        double altura = 1.75678;
        double peso = 72.34567;

        System.out.println("RELATÓRIO DE PRODUTOS:\n");
        System.out.printf("Produto 1: %s\nPreço: R$ %.2f\n\n", produto1, preco1);
        System.out.printf("Produto 2: %s\nPreço R$: %.2f\n\n", produto2, preco2);
        System.out.println("------------------------------------------------\n");
        System.out.println("DADOS PESSOAIS:");
        System.out.printf("Idade: %d anos\nCódigo: %d\nGênero: %c\n\n", idade, codigo, genero);
        System.out.println("------------------------------------------------\n");
        System.out.println("MEDIDAS:");
        System.out.printf("Altura com cinco casas decimais: %.5f\nPeso com três casas decimais: %.3f\nPeso com oito casas decimais: %.8f\n\n", altura, peso, peso);
        System.out.println("------------------------------------------------\n");
        System.out.printf("Resumo:\nO cliente de código %d tem %d anos e pesa %.3f kg.", codigo, idade, peso);



    }
}
