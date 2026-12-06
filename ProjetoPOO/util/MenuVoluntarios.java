import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import modelo.CargoLouvor;
import modelo.Voluntario;
import servico.GerenciadorVoluntarios;

public class MenuVoluntarios {

    static Scanner sc = Main.sc;

    public static void menu(GerenciadorVoluntarios gerenciador) {

        int opcao;

        do {

            System.out.println("\n--- VOLUNTÁRIOS ---\n");
            System.out.println("1 - Cadastrar voluntário");
            System.out.println("2 - Excluir voluntário");
            System.out.println("3 - Atualizar voluntário");
            System.out.println("4 - Listar voluntários");
            System.out.println("5 - Buscar voluntários");
            System.out.println("0 - Voltar");
            System.out.print("\nEscolha: ");

            opcao = lerOpcao();

            switch (opcao) {

                case 1:
                    cadastrarVoluntario(gerenciador);
                    break;

                case 2:
                    excluirVoluntario(gerenciador);
                    break;

                case 3:
                    atualizarVoluntario(gerenciador);
                    break;

                case 4:
                    listarVoluntarios(gerenciador);
                    break;

                case 5:
                    buscarVoluntarios(gerenciador);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private static void cadastrarVoluntario(GerenciadorVoluntarios gerenciador) {

        try {

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            mostrarCargos();
            CargoLouvor funcao = CargoLouvor.porNumero(lerOpcao());

            System.out.print("Telefone (11 dígitos, com DDD): ");
            String telefone = sc.nextLine();

            Voluntario novo = new Voluntario(nome, funcao, telefone);
            gerenciador.adicionarVoluntario(novo);

            System.out.println("Voluntário cadastrado com sucesso!");

        } catch (IOException e) {

            System.out.println("Erro ao salvar no arquivo: " + e.getMessage());
        } catch (IllegalArgumentException e) {

            System.out.println("Dado inválido: " + e.getMessage());
        }
    }

    private static void excluirVoluntario(GerenciadorVoluntarios gerenciador) {

        listarVoluntarios(gerenciador);

        List<Voluntario> voluntarios = gerenciador.getVoluntarios();

        if (voluntarios.isEmpty()) {

            return;
        }

        System.out.println("\nDigite o índice do voluntário que deseja excluir: ");
        int opcao = lerOpcao();

        try {

            gerenciador.removerVoluntario(opcao);
            System.out.println("Voluntário excluído com sucesso!");

        } catch (IOException e) {

            System.out.println("Erro ao excluir voluntário: " + e.getMessage());
        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }

    private static void atualizarVoluntario(GerenciadorVoluntarios gerenciador) {

        listarVoluntarios(gerenciador);

        List<Voluntario> voluntarios = gerenciador.getVoluntarios();

        if (voluntarios.isEmpty()) {

            return;
        }

        System.out.println("\nDigite o índice do voluntário que deseja atualizar: ");
        int opcao = lerOpcao();

        if (opcao < 1 || opcao > voluntarios.size()) {

            System.out.println("Voluntário inexistente!");
            return;
        }

        menuAtualizar(gerenciador, opcao);
    }

    private static void menuAtualizar(GerenciadorVoluntarios gerenciador, int id) {

        int opcao;

        do {

            Voluntario atual = gerenciador.getVoluntarios().get(id - 1);
            Voluntario copia = new Voluntario(atual.getNome(), atual.getFuncao(), atual.getTelefone());

            System.out.println("\nO que deseja atualizar no voluntário:\n");
            System.out.println("1 - Nome");
            System.out.println("2 - Função");
            System.out.println("3 - Telefone");
            System.out.println("0 - Voltar");
            System.out.print("\nDigite uma opção: ");

            opcao = lerOpcao();

            try {

                switch (opcao) {

                    case 1:
                        System.out.println("Digite o novo nome: ");
                        copia.setNome(sc.nextLine());

                        gerenciador.atualizarVoluntario(id, copia);
                        System.out.println("Voluntário atualizado com sucesso!");
                        break;

                    case 2:
                        mostrarCargos();
                        copia.setFuncao(CargoLouvor.porNumero(lerOpcao()));

                        gerenciador.atualizarVoluntario(id, copia);
                        System.out.println("Voluntário atualizado com sucesso!");
                        break;

                    case 3:
                        System.out.println("Digite o novo telefone (11 dígitos, com DDD): ");
                        copia.setTelefone(sc.nextLine());

                        gerenciador.atualizarVoluntario(id, copia);
                        System.out.println("Voluntário atualizado com sucesso!");
                        break;

                    case 0:
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (IOException e) {

                System.out.println("Erro ao atualizar no arquivo: " + e.getMessage());
            } catch (IllegalArgumentException e) {

                System.out.println("Dado inválido: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    private static void listarVoluntarios(GerenciadorVoluntarios gerenciador) {

        List<Voluntario> voluntarios = gerenciador.getVoluntarios();

        if (voluntarios.isEmpty()) {

            System.out.println("\nNenhum voluntário cadastrado.");
            return;
        }

        listarVoluntarios(voluntarios);
    }

    private static void listarVoluntarios(List<Voluntario> voluntarios) {

        System.out.println();

        for (int i = 0; i < voluntarios.size(); i++) {

            Voluntario v = voluntarios.get(i);

            System.out.println((i + 1) + ". " + v.getNome() + " | " + v.getFuncao().getDescricao() + " | "
                    + formatarTelefone(v.getTelefone()));
        }
    }

    private static String formatarTelefone(String telefone) {

        if (telefone == null) {

            return "";
        }

        String numero = telefone.replaceAll("\\D", "");

        if (numero.length() != 11) {

            return telefone;
        }

        return "(" + numero.substring(0, 2) + ") "
                + numero.substring(2, 3) + " "
                + numero.substring(3, 7) + "-"
                + numero.substring(7, 11);
    }

    private static void buscarVoluntarios(GerenciadorVoluntarios gerenciador) {

        System.out.println("Qual critério de busca deseja utilizar?\n");
        System.out.println("1 - Nome");
        System.out.println("2 - Função");
        System.out.println("3 - Telefone");
        System.out.println("0 - Voltar");
        System.out.print("\nDigite uma opção: ");

        int opcao = lerOpcao();

        if (opcao == 0) {

            return;
        }

        if (opcao < 1 || opcao > 3) {

            System.out.println("Opção inválida!");
            return;
        }

        String termo;

        if (opcao == 2) {

            mostrarCargos();
            termo = sc.nextLine();
        } else {

            System.out.println("\nDigite o termo de busca: ");
            termo = sc.nextLine();
        }

        try {

            List<Voluntario> encontrados = gerenciador.buscar(opcao, termo);

            if (encontrados.isEmpty()) {

                System.out.println("Nenhum voluntário encontrado com o termo informado!");
            } else {

                listarVoluntarios(encontrados);
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void mostrarCargos() {

        CargoLouvor[] cargos = CargoLouvor.getOpcoes();

        System.out.println("\nFunção:\n");

        for (int i = 0; i < cargos.length; i++) {

            System.out.println((i + 1) + " - " + cargos[i].getDescricao());
        }

        System.out.print("\nEscolha: ");
    }

    private static int lerOpcao() {

        try {

            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {

            return -1;
        }
    }
}