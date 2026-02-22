import java.util.Scanner;

public class ExercicioSeis {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        double a, b, c, trianguloArea, circuloArea, trapezioArea, quadradoArea, retanguloArea;
        double pi = 3.14159;


        System.out.print("Valor A: ");
        a = sc.nextDouble();
        System.out.print("Valor B: ");
        b = sc.nextDouble();
        System.out.print("Valor C: ");
        c = sc.nextDouble();


        trianguloArea =  (a * c) / 2;
        circuloArea = 3.14159 * (c * c);
        trapezioArea = ( (a + b) * c )/ 2;
        quadradoArea =  b * b;
        retanguloArea = a * b;

        System.out.printf("Triângulo:%.3f\n" , trianguloArea);
        System.out.printf("Círculo:%.3f\n" , circuloArea);
        System.out.printf("Trapézio:%.3f\n" , trapezioArea);
        System.out.printf("Quadrado:%.3f\n" , quadradoArea);
        System.out.printf("Retângulo:%.3f\n" , retanguloArea);


    }
}
