import java.util.Scanner;

public class SomaNumeros {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);

        int numero = 0;
        int soma = 0;

        try {
            System.out.println("Digite números.");
            System.out.println("Digite 0 para finalizar.");

            while (numero != 0) {
                numero = valor.nextInt();
                soma = soma + numero;
            }

            System.out.println("Soma total: " + soma);

        } catch (Exception e) {
            System.out.println("Deu erro");
        }

        valor.close();
    }
}