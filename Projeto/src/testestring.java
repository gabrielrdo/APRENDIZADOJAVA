public class testestring {
    public static void main(String[] args) {

        String nome = "Gabriel";
        String nomeDois = "gaBriEl";
        String nomeMaisculo = nome.toUpperCase();
        String nomeMaisculoDois = nomeDois.toUpperCase();

        String primeiroNome = "Rafael";
        String sobrenome = " Rodrigues";
        String nomeCompleto = primeiroNome.concat(sobrenome);

        int tamanhoDaString = nome.length();
        boolean saoIguais = nomeMaisculo.equals(nomeMaisculoDois);
        System.out.println("O Nome:" + nome + " ele contém " + tamanhoDaString + " caracteres");
        System.out.println(saoIguais);

        System.out.println(nomeCompleto);

        String nomeTres = "Yago";
        String nomeQuatro = "Bernardo";

        int tamanhoNomeTres = nomeTres.length();
        int tamanhoNomeQuatro = nomeQuatro.length();

    }
}