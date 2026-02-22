import java.util.Scanner;

public class ExercicioQuatro {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int horaInicial, horaFinal, duracao;

        System.out.print("Horas que começou: ");
        horaInicial = sc.nextInt();
        System.out.print("Horas que terminou: ");
        horaFinal = sc.nextInt();
        sc.close();


        if (horaInicial < horaFinal) {
            duracao = horaInicial - horaFinal;
        } else {
            duracao = 24 - horaInicial + horaFinal;
        }


        System.out.println("O JOGO DUROU "+ duracao +" HORA(S)");
    }
}