import java.util.Scanner;

public class ContagemDigitos {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);

        try {
            System.out.println("Digite um número inteiro positivo:");
            int numero = valor.nextInt();

            if (numero <= 0) {
                System.out.println("Digite um número positivo.");
            } else {
                String texto = String.valueOf(numero);
                int quantidade = 0;

                for (int i = 0; i < texto.length(); i++) {
                    quantidade++;
                }

                System.out.println("Quantidade de dígitos: " + quantidade);
            }

        } catch (Exception e) {
            System.out.println("Deu erro");
        }

        valor.close();
    }
}