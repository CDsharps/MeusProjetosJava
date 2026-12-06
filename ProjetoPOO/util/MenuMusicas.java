import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import excessoes.BpmInvalidoException;
import excessoes.MusicaJaCadastradaException;
import excessoes.TomInvalidoException;
import modelo.Musica;
import servico.Repertorio;

public class MenuMusicas {

    static Scanner sc = Main.sc;

    public static void menu(Repertorio repertorio) {

        int opcao;

        do {

            System.out.println("\n--- MÚSICAS ---\n");
            System.out.println("1 - Cadastrar música");
            System.out.println("2 - Excluir músicas");
            System.out.println("3 - Atualizar músicas");
            System.out.println("4 - Listar músicas");
            System.out.println("5 - Buscar músicas");
            System.out.println("6 - Abrir cifra");
            System.out.println("0 - Voltar");
            System.out.print("\nEscolha: ");

            opcao = lerOpcao();

            switch (opcao) {

                case 1:
                    cadastrarMusica(repertorio);
                    break;

                case 2:
                    excluirMusica(repertorio);
                    break;

                case 3:
                    atualizarMusica(repertorio);
                    break;

                case 4:
                    listarMusicas(repertorio);
                    break;

                case 5:
                    buscarMusicas(repertorio);
                    break;

                case 6:
                    abrirCifra(repertorio);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private static void cadastrarMusica(Repertorio repertorio) {

        try {

            Musica nova = new Musica();

            System.out.print("Nome: ");
            nova.setNome(sc.nextLine());

            System.out.print("Artista: ");
            nova.setArtista(sc.nextLine());

            System.out.print("Tom (ex: C, D#, Em...): ");
            nova.setTom(sc.nextLine());

            System.out.print("BPM: ");
            nova.setBpm(Integer.parseInt(sc.nextLine()));

            System.out.print("Link da Cifra: ");
            nova.setUrlCifra(sc.nextLine());

            repertorio.adicionarMusica(nova);

        } catch (NumberFormatException e) {

            System.out.println("O BPM deve ser um número!");
        } catch (TomInvalidoException | BpmInvalidoException | MusicaJaCadastradaException e) {

            System.out.println("Erro: " + e.getMessage());
        } catch (IOException e) {

            System.out.println("Erro ao salvar no arquivo: " + e.getMessage());
        } catch (IllegalArgumentException e) {

            System.out.println("Dado inválido: " + e.getMessage());
        }
    }

    private static void excluirMusica(Repertorio repertorio) {

        listarMusicas(repertorio);

        List<Musica> musicas = repertorio.getMusicas();

        if (musicas.isEmpty()) {

            return;
        }

        System.out.print("\nDigite o índice da música que deseja excluir: ");
        int opcao = lerOpcao();

        if (opcao < 1 || opcao > musicas.size()) {

            System.out.println("Música inexistente!");
            return;
        }

        try {

            Musica musicaParaExcluir = musicas.get(opcao - 1);
            boolean removida = repertorio.removerMusica(musicaParaExcluir);

            if (removida) {

                System.out.println("Música excluída com sucesso!");
            } else {

                System.out.println("Música não encontrada.");
            }

        } catch (IOException | TomInvalidoException | BpmInvalidoException e) {

            System.out.println("Erro ao excluir música: " + e.getMessage());
        }
    }

    private static void atualizarMusica(Repertorio repertorio) {

        listarMusicas(repertorio);

        List<Musica> musicas = repertorio.getMusicas();

        if (musicas.isEmpty()) {

            return;
        }

        System.out.print("\nDigite o índice da música que deseja atualizar: ");
        int opcao = lerOpcao();

        if (opcao < 1 || opcao > musicas.size()) {

            System.out.println("Música inexistente!");
            return;
        }

        menuAtualizar(repertorio, opcao);
    }

    private static void listarMusicas(Repertorio repertorio) {

        List<Musica> musicas = repertorio.getMusicas();

        if (musicas.isEmpty()) {

            System.out.println("Nenhuma música cadastrada.");
            return;
        }

        listarMusicas(musicas);
    }

    private static void listarMusicas(List<Musica> musicas) {

        System.out.println();

        for (int i = 0; i < musicas.size(); i++) {

            Musica m = musicas.get(i);

            System.out.println((i + 1) + ". " + m.getNome() + ", " + m.getArtista() + " | Tom: " + capitalizarPrimeira(m.getTom())
                    + " | BPM: " + m.getBpm());
        }
    }

    public static String capitalizarPrimeira(String texto) {

        if (texto == null || texto.isEmpty()) {

            return texto;
        }

        return texto.substring(0, 1).toUpperCase() + texto.substring(1);
    }

    private static int lerOpcao() {

        try {

            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {

            return -1;
        }
    }

    private static void menuAtualizar(Repertorio repertorio, int id) {

        int opcao;

        do {

            System.out.println("O que deseja atualizar na música:\n");
            System.out.println("1 - Nome");
            System.out.println("2 - Artista");
            System.out.println("3 - Tom");
            System.out.println("4 - BPM");
            System.out.println("5 - Link da Cifra");
            System.out.println("0 - Voltar");

            System.out.print("\nDigite uma opção: ");
            opcao = lerOpcao();

            try {

                Musica atual = repertorio.getMusicas().get(id - 1);
                Musica copia = new Musica(atual.getNome(), atual.getArtista(), atual.getTom(), atual.getBpm(),
                        atual.getUrlCifra());

                switch (opcao) {

                    case 1:
                        System.out.print("Digite o novo nome: ");
                        copia.setNome(sc.nextLine());

                        repertorio.atualizarMusica(id, copia);
                        System.out.println("\nMúsica atualizada com sucesso!");
                        break;

                    case 2:
                        System.out.print("Digite o novo artista: ");
                        copia.setArtista(sc.nextLine());

                        repertorio.atualizarMusica(id, copia);
                        System.out.println("\nMúsica atualizada com sucesso!");
                        break;

                    case 3:
                        System.out.print("Digite o novo tom: ");
                        copia.setTom(sc.nextLine());

                        repertorio.atualizarMusica(id, copia);
                        System.out.println("\nMúsica atualizada com sucesso!");
                        break;

                    case 4:
                        System.out.print("Digite o novo BPM: ");
                        copia.setBpm(Integer.parseInt(sc.nextLine()));

                        repertorio.atualizarMusica(id, copia);
                        System.out.println("\nMúsica atualizada com sucesso!");
                        break;

                    case 5:
                        System.out.print("Digite o novo link da cifra: ");
                        copia.setUrlCifra(sc.nextLine());

                        repertorio.atualizarMusica(id, copia);
                        System.out.println("\nMúsica atualizada com sucesso!");
                        break;

                    case 0:
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException e) {

                System.out.println("O BPM deve ser um número!");

            } catch (IllegalArgumentException e) {

                System.out.println("Dado inválido: " + e.getMessage());

            } catch (IOException e) {

                System.out.println("Erro ao atualizar música no arquivo: " + e.getMessage());

            } catch (TomInvalidoException | BpmInvalidoException | MusicaJaCadastradaException e) {

                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    private static void buscarMusicas(Repertorio repertorio) {

        System.out.println("Qual critério de busca deseja utilizar?\n");
        System.out.println("1 - Nome");
        System.out.println("2 - Artista");
        System.out.println("3 - Tom");
        System.out.println("4 - BPM");
        System.out.println("0 - Voltar");

        System.out.print("\nDigite uma opção: ");
        int opcao = lerOpcao();

        if (opcao == 0) {

            return;
        }

        if (opcao < 1 || opcao > 4) {

            System.out.println("Opção inválida!");
            return;
        }

        System.out.print("\nDigite o termo de busca: ");

        try {

            List<Musica> musicasEncontradas = repertorio.buscar(opcao, sc.nextLine());

            if (musicasEncontradas.isEmpty()) {

                System.out.println("Nenhuma música encontrada com o termo informado!");
            } else {

                listarMusicas(musicasEncontradas);
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void abrirCifra(Repertorio repertorio) {

        listarMusicas(repertorio);

        List<Musica> musicas = repertorio.getMusicas();

        if (musicas.isEmpty()) {

            return;
        }

        System.out.print("\nDigite o índice da música que deseja abrir a cifra: ");
        int opcao = lerOpcao();

        if (opcao < 1 || opcao > musicas.size()) {

            System.out.println("Música inexistente!");
            return;
        }

        Musica musicaSelecionada = musicas.get(opcao - 1);

        Navegador.abrirLink(musicaSelecionada.getUrlCifra());
    }
}