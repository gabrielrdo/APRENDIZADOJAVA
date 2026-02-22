public class Treinamento{
    public static void main(String[] args){


        String product1 = "computer";
        String produtc2 = "Office desk";

        int age = 30;
        int code = 5290;
        char gender = 'f';

       double precie1 = 2100.0;
       double precie2 = 650.50;
       double measure = 53.234567;

        System.out.println("Products: ");
        System.out.printf("%s, which price is $ %.2f %nOffice desk,which price is $ %.2f", product1, precie1, precie2);
        System.out.println("\n");
        System.out.printf("Record: %d years old, code %d and gender: %s", age, code, gender);
        System.out.println("\n");
        System.out.printf("Measue with eight decimal places: %f \nRouded (three decimal places): %.3f\nUS decimal point: %.3f", measure, measure, measure);


    }
}
