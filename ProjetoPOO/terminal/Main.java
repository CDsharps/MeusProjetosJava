package terminal;
import java.io.IOException;
import java.util.Scanner;

import excessoes.BpmInvalidoException;
import excessoes.TomInvalidoException;
import servico.*;
import utilidade.Metodos;

public class Main {

    static Scanner sc = Metodos.sc;

    public static void main(String[] args) {

        Repertorio repertorio;

        try {

            repertorio = new Repertorio();
        } catch (IOException | TomInvalidoException | BpmInvalidoException e) {

            System.out.println("Erro ao inicializar o repertório: " + e.getMessage());
            return;
        }

        Banda banda;

        try {

            banda = new Banda();
        } catch (IOException e) {

            System.out.println("Erro ao inicializar a banda: " + e.getMessage());
            return;
        }

        Agenda agenda;

        try {

            agenda = new Agenda();
        } catch (IOException | BpmInvalidoException | TomInvalidoException | IllegalArgumentException e) {

            System.out.println("Erro ao inicializar a agenda: " + e.getMessage());
            return;
        }

        int opcao;

        do {

            System.out.println("\n===== MENU PRINCIPAL =====\n");
            System.out.println("1. Repertório");
            System.out.println("2. Banda");
            System.out.println("3. Agenda");
            System.out.println("0. Sair");
            System.out.print("\nEscolha uma opção: ");

            opcao = Metodos.lerOpcao();

            switch (opcao) {

                case 1:
                    MenuRepertorio.menu(repertorio);
                    break;

                case 2:
                    MenuBanda.menu(banda);
                    break;

                case 3:
                    MenuAgenda.menu(agenda, banda, repertorio);
                    break;

                case 0:
                    System.out.println("Saindo do programa...");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);
    }
}