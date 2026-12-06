import java.io.IOException;
import java.util.Scanner;

import excessoes.BpmInvalidoException;
import excessoes.TomInvalidoException;
import servico.GerenciadorVoluntarios;
import servico.Repertorio;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Repertorio repertorio;

        try {

            repertorio = new Repertorio();
        } catch (IOException | TomInvalidoException | BpmInvalidoException e) {

            System.out.println("Erro ao inicializar o repertório: " + e.getMessage());
            return;
        }

        GerenciadorVoluntarios gerenciadorVoluntarios;

        try {

            gerenciadorVoluntarios = new GerenciadorVoluntarios();
        } catch (IOException e) {

            System.out.println("Erro ao inicializar o gerenciador de voluntários: " + e.getMessage());
            return;
        }

        int opcao;

        do {

            System.out.println("\n===== MENU PRINCIPAL =====\n");
            System.out.println("1. Repertório");
            System.out.println("2. Voluntários");
            System.out.println("3. Escalas");
            System.out.println("0. Sair");
            System.out.print("\nEscolha uma opção: ");

            opcao = lerOpcao();

            switch (opcao) {

                case 1:
                    MenuMusicas.menu(repertorio);
                    break;

                case 2:
                    MenuVoluntarios.menu(gerenciadorVoluntarios);
                    break;

                case 3:
                    MenuEscalas.menu();
                    break;

                case 0:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);
    }

    private static int lerOpcao() {

        try {

            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {

            System.out.println("Opção inválida. Digite um número inteiro.");
            return -1;
        }
    }
}