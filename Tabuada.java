import java.util.Scanner;

public class Tabuada {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);

        int numero = 0;

        try {
            System.out.println("Digite um número:");
            numero = valor.nextInt();

            for (int i = 1; i <= 10; i++) {
                System.out.println(numero + " x " + i + " = " + (numero * i));
            }

        } catch (Exception e) {
            System.out.println("Deu erro");
        }

        valor.close();
    }
}