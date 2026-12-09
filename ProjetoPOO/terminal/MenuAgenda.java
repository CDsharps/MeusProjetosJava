package terminal;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import excessoes.BpmInvalidoException;
import excessoes.TomInvalidoException;
import modelo.Escala;
import modelo.Musica;
import modelo.TipoCulto;
import modelo.Voluntario;
import servico.Agenda;
import servico.Banda;
import servico.Repertorio;
import utilidade.Metodos;

public class MenuAgenda {

    static Scanner sc = Metodos.sc;

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    public static void menu(Agenda gerenciador, Banda banda, Repertorio repertorio) {

        int opcao;

        do {

            System.out.println("\n--- ESCALAS ---\n");
            System.out.println("1 - Cadastrar escala");
            System.out.println("2 - Excluir escala");
            System.out.println("3 - Atualizar escala");
            System.out.println("4 - Listar escalas");
            System.out.println("0 - Voltar");
            System.out.print("\nEscolha: ");

            opcao = Metodos.lerOpcao();

            switch (opcao) {

                case 1:
                    cadastrarEscala(gerenciador, banda, repertorio);
                    break;

                case 2:
                    excluirEscala(gerenciador);
                    break;

                case 3:
                    atualizarEscala(gerenciador, banda, repertorio);
                    break;

                case 4:
                    listarEscalas(gerenciador);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private static void cadastrarEscala(Agenda gerenciador, Banda banda, Repertorio repertorio) {

        try {

            TipoCulto tipoCulto = lerTipoCulto();
            LocalDate data = lerData();
            LocalTime horario = lerHorario(data);
            List<Voluntario> voluntariosEscalados = selecionarBanda(banda);
            List<Musica> musicasSelecionadas = selecionarMusicas(repertorio);

            Escala nova = new Escala();
            nova.setTipoCulto(tipoCulto);
            nova.setData(data, true);
            nova.setHorario(horario, data);
            nova.setBanda(voluntariosEscalados);
            nova.setSelecao(musicasSelecionadas);

            gerenciador.adicionarEscala(nova);

        } catch (IOException e) {

            System.out.println("Erro ao salvar escala: " + e.getMessage());
        } catch (IllegalArgumentException e) {

            System.out.println("\nDado inválido: " + e.getMessage());
        }
    }

    private static void excluirEscala(Agenda gerenciador) {

        List<Escala> escalas = gerenciador.getEscalas();

        if (escalas.isEmpty()) {

            System.out.println("\nNenhuma escala cadastrada.");
            return;
        }

        listarEscalas(gerenciador);

        System.out.print("\nDigite o índice da escala que deseja excluir: ");
        int opcao = Metodos.lerOpcao();

        try {

            gerenciador.removerEscala(opcao);
            System.out.println("Escala excluída com sucesso!");

        } catch (IOException | BpmInvalidoException | TomInvalidoException e) {

            System.out.println("Erro ao excluir escala: " + e.getMessage());
        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }

    private static void atualizarEscala(Agenda gerenciador, Banda banda, Repertorio repertorio) {

        List<Escala> escalas = gerenciador.getEscalas();

        if (escalas.isEmpty()) {

            System.out.println("\nNenhuma escala cadastrada.");
            return;
        }

        listarEscalas(gerenciador);

        System.out.print("\nDigite o índice da escala que deseja atualizar: ");
        int opcao = Metodos.lerOpcao();

        try {

            gerenciador.buscarPorID(opcao);
            menuAtualizarEscala(gerenciador, opcao, banda, repertorio);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }

    private static void menuAtualizarEscala(Agenda gerenciador, int id, Banda banda, Repertorio repertorio) {

        int opcao;

        do {

            Escala atual = gerenciador.buscarPorID(id);
            Escala copia = clonarEscala(atual);

            System.out.println("\nO que deseja atualizar na escala:\n");
            System.out.println("1 - Tipo de culto");
            System.out.println("2 - Data");
            System.out.println("3 - Horário");
            System.out.println("4 - Banda");
            System.out.println("5 - Seleção de músicas");
            System.out.println("0 - Voltar");
            System.out.print("\nDigite uma opção: ");

            opcao = Metodos.lerOpcao();

            try {

                switch (opcao) {

                    case 1:
                        copia.setTipoCulto(lerTipoCulto());
                        gerenciador.atualizarEscala(id, copia);
                        System.out.println("Tipo de culto atualizado com sucesso!");
                        break;

                    case 2:
                        LocalDate novaData = lerData();
                        copia.setData(novaData, false);
                        copia.setHorario(copia.getHorario(), novaData);
                        gerenciador.atualizarEscala(id, copia);
                        System.out.println("Data atualizada com sucesso!");
                        break;

                    case 3:
                        LocalTime novoHorario = lerHorario(copia.getData());
                        copia.setHorario(novoHorario, copia.getData());
                        gerenciador.atualizarEscala(id, copia);
                        System.out.println("Horário atualizado com sucesso!");
                        break;

                    case 4:
                        copia.setBanda(selecionarBanda(banda));
                        gerenciador.atualizarEscala(id, copia);
                        System.out.println("Banda atualizada com sucesso!");
                        break;

                    case 5:
                        copia.setSelecao(selecionarMusicas(repertorio));
                        gerenciador.atualizarEscala(id, copia);
                        System.out.println("Seleção de músicas atualizada com sucesso!");
                        break;

                    case 0:
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (IOException | BpmInvalidoException | TomInvalidoException e) {

                System.out.println("Erro ao atualizar escala: " + e.getMessage());
            } catch (IllegalArgumentException e) {

                System.out.println("Dado inválido: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    private static void listarEscalas(Agenda gerenciador) {

        List<Escala> escalas = gerenciador.getEscalas();

        if (escalas.isEmpty()) {

            System.out.println("\nNenhuma escala cadastrada.");
            return;
        }

        System.out.println();

        for (int i = 0; i < escalas.size(); i++) {

            Escala e = escalas.get(i);

            System.out.println("\n" + (i + 1) + ". "
                    + e.getData().format(FORMATO_DATA) + " | "
                    + e.getHorario().format(FORMATO_HORA) + " | "
                    + e.getTipoCulto().getDescriçao());

            System.out.print("   Banda: ");

            if (e.getBanda().isEmpty()) {

                System.out.println("Nenhuma");
            } else {
                for (int j = 0; j < e.getBanda().size(); j++) {

                    Voluntario v = e.getBanda().get(j);

                    if (j > 0) {

                        System.out.print(", ");
                    }

                    String funcaoTxt = v.getFuncao() != null ? v.getFuncao().getDescricao() : "Sem função";
                    System.out.print(v.getNome() + " (" + funcaoTxt + ")");
                }

                System.out.println();
            }

            System.out.print("   Músicas: ");

            if (e.getSelecao().isEmpty()) {

                System.out.println("Nenhuma");
            } else {
                for (int j = 0; j < e.getSelecao().size(); j++) {

                    Musica m = e.getSelecao().get(j);

                    if (j > 0) {

                        System.out.println();
                    }

                    if (j == 0) {

                        System.out.print(m.getNome() + " [" + m.getTom() + " | " + m.getBpm() + " BPM]");
                        continue;
                    }

                    System.out.print("            " + m.getNome() + " [" + m.getTom() + " | " + m.getBpm() + " BPM]");
                }

                System.out.println();
            }
        }
    }

    private static Escala clonarEscala(Escala origem) {

        Escala copia = new Escala();
        copia.setTipoCulto(origem.getTipoCulto());
        copia.setData(origem.getData(), false);
        copia.setHorario(origem.getHorario(), origem.getData());
        copia.setBanda(new ArrayList<>(origem.getBanda()));
        copia.setSelecao(new ArrayList<>(origem.getSelecao()));
        return copia;
    }

    private static TipoCulto lerTipoCulto() {

        TipoCulto[] tipos = TipoCulto.getOpcoes();

        System.out.println("\nTipo de culto:\n");

        for (int i = 0; i < tipos.length; i++) {

            System.out.println((i + 1) + " - " + tipos[i].getDescriçao());
        }

        System.out.print("\nEscolha: ");
        return TipoCulto.porNumero(Metodos.lerOpcao());
    }

    private static LocalDate lerData() {

        while (true) {

            System.out.print("Data (dd/MM/yyyy): ");
            String entrada = sc.nextLine().trim();

            try {

                return LocalDate.parse(entrada, FORMATO_DATA);
            } catch (DateTimeParseException e) {

                System.out.println("Data inválida! Use o formato dd/MM/yyyy.");
            }
        }
    }

    private static LocalTime lerHorario(LocalDate dataReferencia) {

        while (true) {

            System.out.print("Horário (HH:mm): ");
            String entrada = sc.nextLine().trim();

            try {

                LocalTime hora = LocalTime.parse(entrada, FORMATO_HORA);

                if (dataReferencia != null && dataReferencia.isEqual(LocalDate.now())
                        && hora.isBefore(LocalTime.now())) {

                    System.out.println("O horário não pode ser no passado para a data de hoje.");
                    continue;
                }

                return hora;
            } catch (DateTimeParseException e) {

                System.out.println("Horário inválido! Use o formato HH:mm.");
            }
        }
    }

    private static List<Voluntario> selecionarBanda(Banda banda) {

        List<Voluntario> disponiveis = banda.getVoluntarios();

        if (disponiveis.isEmpty()) {

            throw new IllegalArgumentException("Nenhum voluntário cadastrado na banda!");
        }

        System.out.println("\nVoluntários disponíveis:\n");
        for (int i = 0; i < disponiveis.size(); i++) {

            Voluntario v = disponiveis.get(i);
            System.out.println((i + 1) + ". " + v.getNome() + " | " + v.getFuncao().getDescricao());
        }

        System.out.print("\nQuantos voluntários deseja escalar? ");
        int qtd = Metodos.lerOpcao();

        if (qtd <= 0) {

            throw new IllegalArgumentException("A banda deve ter pelo menos 1 voluntário.");
        }

        if (qtd > disponiveis.size()) {

            throw new IllegalArgumentException(
                    "Quantidade maior que o total de voluntários disponíveis (" + disponiveis.size() + ").");
        }

        List<Voluntario> escolhidos = new ArrayList<>();

        int i = 0;
        while (i < qtd) {

            System.out.print("Escolha o número do voluntário " + (i + 1) + ": ");
            int idx = Metodos.lerOpcao();

            if (idx < 1 || idx > disponiveis.size()) {

                throw new IllegalArgumentException("Voluntário inexistente!");
            }

            Voluntario candidato = disponiveis.get(idx - 1);

            if (jaEstaNaLista(escolhidos, candidato)) {

                System.out.println("Esse voluntário já foi adicionado nesta escala! Escolha outro.");
                continue;
            }

            escolhidos.add(candidato);
            i++;
        }

        return escolhidos;
    }

    private static boolean jaEstaNaLista(List<Voluntario> lista, Voluntario candidato) {

        String telCandidato = candidato.getTelefone() != null
                ? candidato.getTelefone().replaceAll("\\D", "")
                : "";

        for (Voluntario v : lista) {

            String telExistente = v.getTelefone() != null
                    ? v.getTelefone().replaceAll("\\D", "")
                    : "";

            boolean mesmoTelefone = !telCandidato.isEmpty() && telCandidato.equals(telExistente);
            boolean mesmoNome = v.getNome() != null && candidato.getNome() != null
                    && v.getNome().equalsIgnoreCase(candidato.getNome());

            if (mesmoTelefone || (telCandidato.isEmpty() && mesmoNome)) {

                return true;
            }
        }

        return false;
    }

    private static List<Musica> selecionarMusicas(Repertorio repertorio) {

        List<Musica> disponiveis = repertorio.getMusicas();

        if (disponiveis.isEmpty()) {

            throw new IllegalArgumentException("Nenhuma música cadastrada no repertório!");
        }

        System.out.println("\nMúsicas disponíveis:\n");
        for (int i = 0; i < disponiveis.size(); i++) {

            Musica m = disponiveis.get(i);
            System.out.println((i + 1) + ". " + m.getNome() + " - " + m.getArtista()
                    + " | Tom: " + m.getTom() + " | " + m.getBpm() + " BPM");
        }

        System.out.print("\nQuantas músicas deseja selecionar? ");
        int qtd = Metodos.lerOpcao();

        if (qtd <= 0) {

            throw new IllegalArgumentException("A seleção deve ter pelo menos 1 música.");
        }

        List<Musica> escolhidas = new ArrayList<>();

        for (int i = 0; i < qtd; i++) {

            System.out.print("Escolha o número da música " + (i + 1) + ": ");
            int idx = Metodos.lerOpcao();

            if (idx < 1 || idx > disponiveis.size()) {

                throw new IllegalArgumentException("Música inexistente!");
            }

            escolhidas.add(disponiveis.get(idx - 1));
        }

        return escolhidas;
    }
}