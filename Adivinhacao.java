import java.util.Scanner;
import java.util.Random;

public class Adivinhacao {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);
        Random aleatorio = new Random();

        int numero = aleatorio.nextInt(100) + 1;
        int palpite = 0;

        try {
            while (palpite != numero) {

                System.out.println("Digite um número entre 1 e 100:");
                palpite = valor.nextInt();

                if (palpite == numero) {
                    System.out.println("Acertou");

                } else if (palpite < numero) {
                    System.out.println("Maior.");

                } else {
                    System.out.println("Menor.");
                }
            }

        } catch (Exception e) {
            System.out.println("Deu erro");
        }
        valor.close();
    }
}