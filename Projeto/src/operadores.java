public class operadores {
    public static void main(String[] orgs){
       double pao = 10.50;
       double queijo = 7.00;
       double acucar = 1.00;
       double desconto = 5.00;
       int pessoasFamilia = 4;


       double valorTotal = pao + queijo + acucar;
       double valorTotalComDesconto = valorTotal - desconto;
       double valorDivididoComMarido = valorTotalComDesconto / 2;
       double valorDivididoFamilia = valorTotalComDesconto / pessoasFamilia;
       double valorTotalMensal = valorTotalComDesconto * 30;
       double valorMensalFamilia = valorTotalMensal / pessoasFamilia;

       System.out.println("Valor Total = R$" + valorTotal);
       System.out.println("Valor ToTal com Desconto = R$" + valorTotalComDesconto);
       System.out.println("Valor Dividido = R$" + valorDivididoComMarido );
       System.out.println("Valor Dividido com Familia = R$" + valorDivididoFamilia );

       System.out.println("Valor Gasto Mensal = R$" + valorTotalMensal);
       System.out.println("Valor Mensal Divido com a Familia = R$" + valorMensalFamilia);
    }
}
