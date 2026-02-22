import java.util.Scanner;

/*

    2 * 3 = 6

    6 / 3 = 2

    6 / 2 = 3

    3 * 1 = 3

    3 * 2 = 6

    ...

    6 * 24 = 144

    144 / 24 = 6
 */

/*

    JavaScanner
     - Scanner
        - nextInt

     ExerciocioTres
      - main

 */

public class ExercicioTres {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int resposta1, resposta2;

        System.out.print("Primeiro Número: ");
        resposta1 = sc.nextInt();
        System.out.print("Segundo Número: ");
        resposta2 = sc.nextInt();
        sc.close();

        // true ||(ou) true == true, true || false == true, true && false == false, true && true = true

        if (resposta1 % resposta2 == 0 || resposta2 % resposta1 == 0) { // <---- Estrutura condicional / Setença logica
            System.out.print("São Multiplos");
        } else {
            System.out.print("Não são Multiplos");
        }
    }
}
