import java.util.Scanner;

public class Menu {
    public static void main(String args[]) {
        Scanner valor = new Scanner(System.in);

        try {
            System.out.println("MENU");
            System.out.println("1 - Área do quadrado");
            System.out.println("2 - Área do círculo");
            System.out.println("3 - Perímetro do retângulo");
            System.out.println("4 - Sair");

            int opcao = valor.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o lado do quadrado:");
                    double lado = valor.nextDouble();

                    System.out.println("Área: " + (lado * lado));
                    break;

                case 2:
                    System.out.println("Digite o raio do círculo:");
                    double raio = valor.nextDouble();

                    System.out.println("Área: " + (Math.PI * raio * raio));
                    break;

                case 3:
                    System.out.println("Digite a base do retângulo:");
                    double base = valor.nextDouble();

                    System.out.println("Digite a altura do retângulo:");
                    double altura = valor.nextDouble();

                    System.out.println("Perímetro: " + (2 * (base + altura)));
                    break;

                case 4:
                    System.out.println("Encerrado.");
                    break;

                default:
                    System.out.println("Inválido");
                    break;
            }

        } catch (Exception e) {
            System.out.println("Deu erro");
        }

        valor.close();
    }
}