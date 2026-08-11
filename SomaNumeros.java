import java.util.Scanner;

public class SomaNumeros {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);

        int numero;
        int soma = 0;

        try {
            System.out.println("Digite números.");
            System.out.println("Digite 0 para finalizar.");

            do {
                numero = valor.nextInt();
                soma = soma + numero;
            } while (numero != 0);

            System.out.println("Soma total: " + soma);

        } catch (Exception e) {
            System.out.println("Deu erro");
        }

        valor.close();
    }
}
