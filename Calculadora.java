import java.util.Scanner;

public class Calculadora {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);

        int a = 0;
        int b = 0;

        try {
            System.out.println("Digite o primeiro número:");
            a = valor.nextInt();

            System.out.println("Digite o segundo número:");
            b = valor.nextInt();
        } catch (Exception e) {
            System.out.println("Deu erro");
        }

        try {
            System.out.println("\nOperações:");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("5 - Módulo");

            int opcao = valor.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Resultado: " + (a + b));
                    break;

                case 2:
                    System.out.println("Resultado: " + (a - b));
                    break;

                case 3:
                    System.out.println("Resultado: " + (a * b));
                    break;

                case 4:
                    System.out.println("Resultado: " + (a / b));
                    break;

                case 5:
                    System.out.println("Resultado: " + (a % b));
                    break;

                default:
                    System.out.println("inválido");
                    break;
            }

        } catch (Exception e) {
            System.out.println("Deu erro");
        }

        valor.close();
    }
}