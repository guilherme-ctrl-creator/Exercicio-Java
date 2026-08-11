import java.util.Scanner;

public class Idade {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);

        int idade = 0;

        try {
            System.out.println("Digite sua idade:");
            idade = valor.nextInt();

            if (idade >= 60) {
                System.out.println("Idoso.");
            } else if (idade >= 18) {
                System.out.println("Maior de idade.");
            } else {
                System.out.println("Menor de idade.");
            }

        } catch (Exception e) {
            System.out.println("Deu erro");
        }

        valor.close();
    }
}