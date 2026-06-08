import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nome = "";
        int idade = 0;
        int opc;

        do {

            System.out.println("\n=====SISTEMA DE CADASTRO=====");
            System.out.println("1. CADASTRAR");
            System.out.println("2. CONSULTAR");
            System.out.println("3. SAIR");
            System.out.println("============================");
            System.out.println("ESCOLHA UMA OPÇÃO: ");

            opc = scanner.nextInt();
            scanner.nextLine();

            switch (opc) {
                case 1:
                    System.out.println("====CADASTRO====");

                    System.out.println("DIGITE SEU NOME: ");
                    nome = scanner.nextLine();

                    System.out.println("DIGITE SUA IDADE: ");
                    idade = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Cadastrado com sucesso: " + nome + " (" + idade + " anos).");
                    break;
                case 2:
                    System.out.println("====CONSULTA====");
                    System.out.println("Nome: " + nome);
                    System.out.println("Idade: " + idade);
                    break;
                case 3:
                    System.out.println("SAINDO DO SISTEMA...");
                    break;
                default:
                    System.out.println("OPÇÃO INVÁLIDA");
                    break;
            }
        } while (opc != 3);
        scanner.close();
    }
}