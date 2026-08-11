import java.util.Scanner;

public class Temperatura {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);

        try {
            System.out.println("Conversão de temperatura");
            System.out.println("1 - Celsius para Fahrenheit");
            System.out.println("2 - Fahrenheit para Celsius");

            int opcao = valor.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Digite a temperatura em Celsius:");
                    double celsius = valor.nextDouble();

                    double fahrenheit = (celsius * 9 / 5) + 32;

                    System.out.println("Temperatura em Fahrenheit: " + fahrenheit);
                    break;

                case 2:
                    System.out.println("Digite a temperatura em Fahrenheit:");
                    double fahrenheit2 = valor.nextDouble();

                    double celsius2 = (fahrenheit2 - 32) * 5 / 9;

                    System.out.println("Temperatura em Celsius: " + celsius2);
                    break;

                default:
                    System.out.println("inválidO");
                    break;
            }

        } catch (Exception e) {
            System.out.println("Deu erro");
        }

        valor.close();
    }
}