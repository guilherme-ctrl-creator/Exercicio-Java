import java.util.Scanner;

public class ParImpar {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);

        int numero = 0;

        try {
            do {
                System.out.println("Digite um número (-1 para sair):");
                numero = valor.nextInt();

                if (numero != -1) {
                    if (numero % 2 == 0) {
                        System.out.println("Par.");
                    } else {
                        System.out.println("Ímpar.");
                    }
                }

            } while (numero != -1);

            System.out.println("Encerrado.");

        } catch (Exception e) {
            System.out.println("Deu erro");
        }

        valor.close();
    }
}