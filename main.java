import java.util.Scanner;
import model.*;

void main() {

    Scanner sc = new Scanner(System.in);
    int opcao;

    do {
        System.out.println("\n===== MENU PRINCIPAL =====");
        System.out.println("1 - Array e índice inválido");
        System.out.println("2 - Exceção de idade inválida");
        System.out.println("3 - Capturar e relançar exceção");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");

        opcao = sc.nextInt();

        switch (opcao) {

            // QUESTÃO 4
            case 1:

                int[] numeros = new int[5];
                System.out.println("\nDigite 5 números:");

                for (int i = 0; i < numeros.length; i++) {
                    System.out.print("Número " + (i + 1) + ": ");
                    numeros[i] = sc.nextInt();
                }

                System.out.print("Digite o índice que deseja acessar: ");
                int indice = sc.nextInt();

                try {
                    System.out.println("Valor encontrado: " + numeros[indice]);
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Erro: índice inválido!");
                }
                break;

                // QUESTÃO 5
            case 2:

                System.out.print("\nDigite a idade da pessoa: ");
                int idade = sc.nextInt();

                try {
                    Pessoa pessoa = new Pessoa(idade);
                    System.out.println("Idade cadastrada: " + pessoa.getIdade());
                } catch (Idade e) {
                    System.out.println("Erro: " + e.getMessage());
                }
                break;

                // QUESTÃO 6
            case 3:

                try {
                    try {
                        int resultado = 10 / 0;
                    } catch (ArithmeticException e) {
                        throw new RuntimeException("Erro ao realizar o cálculo.", e);
                    }
                } catch (RuntimeException e) {
                    System.out.println("\nNova exceção: " + e.getMessage());
                    System.out.println("Causa original: " + e.getCause());
                    System.out.println("Mensagem da causa: "  + e.getCause().getMessage());
                }
                break;

                case 0:
                    System.out.println("\nPrograma encerrado!");
                    break;

                    default:
                        System.out.println("\nOpção inválida!");
        }
    } while (opcao != 0);

    sc.close();
}
