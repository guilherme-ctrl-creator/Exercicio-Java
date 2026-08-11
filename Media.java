import java.util.InputMismatchException;
import java.util.Scanner;

public class Media {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);

        double numero1 = 0;
        double numero2 = 0;
        double numero3 = 0;

        try {
            System.out.println("Digite o primeiro número:");
            numero1 = valor.nextDouble();

        } catch (Exception e) {
            System.out.println("Erro ao digitar o primeiro número.");
        }

        try {
            System.out.println("Digite o segundo número:");
            numero2 = valor.nextDouble();

        } catch (Exception e) {
            System.out.println("Erro ao digitar o segundo número.");
        }

        try {
            System.out.println("Digite o terceiro número:");
            numero3 = valor.nextDouble();

        } catch (Exception e) {
            System.out.println("Erro ao digitar o terceiro número.");
        }

        try {
            if (numero1 <= 0 || numero2 <= 0 || numero3 <= 0) {
                System.out.println("Os números devem ser positivos.");
            } else {
                double media = (numero1 + numero2 + numero3) / 3;

                System.out.println("Média: " + media);
            }

        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida! Você deve digitar um número decimal válido.");
        } catch (NumberFormatException e) {
            System.out.println("Falha na conversão do formato numérico.");
        } catch (Exception e) {
            System.out.println("Deu erro");
        }

        valor.close();
    }
}