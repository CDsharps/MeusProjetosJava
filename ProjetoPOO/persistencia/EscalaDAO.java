package persistencia;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import excessoes.BpmInvalidoException;
import excessoes.TomInvalidoException;

import java.io.BufferedReader;

import modelo.Escala;
import utilidade.Metodos;
import modelo.Musica;
import modelo.Voluntario;
import modelo.TipoCulto;
import modelo.CargoLouvor;

public class EscalaDAO {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    public void salvarEscala(Escala escala) throws IOException {

        File arquivo = Arquivo.getArquivoEscala();

        int proximoId = Metodos.gerarProximoId(arquivo);

        try (FileWriter fw = new FileWriter(arquivo, true);
                PrintWriter pw = new PrintWriter(fw)) {

            String delimitada = formatarLinha(proximoId, escala);

            pw.println(delimitada);
            System.out.println("\nEscala salva com suesso!");
        }
    }

    public void excluirEscala(int ID) throws IOException, BpmInvalidoException, TomInvalidoException {

        List<Escala> escalas = listaEscalas();

        if (ID > 0 && ID <= escalas.size()) {

            escalas.remove(ID - 1);
            reescreverArquivo(escalas);
        }
    }

    public void atualizarEscala(int ID, Escala nova) throws IOException, BpmInvalidoException, TomInvalidoException {

        List<Escala> escalas = listaEscalas();

        if (ID > 0 && ID <= escalas.size()) {

            escalas.set(ID - 1, nova);
            reescreverArquivo(escalas);
        }
    }

    public List<Escala> listaEscalas() throws IOException, BpmInvalidoException, TomInvalidoException {

        List<Escala> escalas = new ArrayList<>();
        File arquivo = Arquivo.getArquivoEscala();

        if (!arquivo.exists()) {

            return escalas;
        }

        try (BufferedReader leia = new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = leia.readLine()) != null) {

                if (linha.isBlank()) {

                    continue;
                }

                String[] partes = linha.split("\\|", -1);

                if (partes.length >= 6) {

                    TipoCulto tipoCulto = TipoCulto.valueOf(partes[1].trim());
                    LocalDate data = LocalDate.parse(partes[2].trim(), FORMATO_DATA);
                    LocalTime horario = LocalTime.parse(partes[3].trim(), FORMATO_HORA);

                    List<Voluntario> banda = parsearBanda(partes[4].trim());
                    List<Musica> selecao = parsearSelecao(partes[5].trim(), linha);

                    Escala escala = new Escala();
                    escala.setData(data);
                    escala.setHorario(horario);
                    escala.setTipoCulto(tipoCulto);
                    escala.setSelecao(selecao);
                    escala.setBanda(banda);

                    escalas.add(escala);
                }
            }
        }

        return escalas;
    }

    private List<Voluntario> parsearBanda(String textoBanda) {

        List<Voluntario> banda = new ArrayList<>();

        if (textoBanda.isBlank()) {

            return banda;
        }

        String[] itens = textoBanda.split(";");

        for (String item : itens) {

            Voluntario v = new Voluntario();

            String semNumero = item.trim().replaceAll("^\\d+\\)\\s*", "");
            String[] campos = semNumero.split("~", -1);

            if (campos.length >= 2) {

                v.setNome(campos[0].trim());
                v.setFuncao(CargoLouvor.valueOf(campos[1].trim()));
                banda.add(v);
            }
        }

        return banda;
    }

    private List<Musica> parsearSelecao(String textoSelecao, String linhaOriginal)
            throws BpmInvalidoException, TomInvalidoException {

        List<Musica> selecao = new ArrayList<>();

        if (textoSelecao.isBlank()) {

            return selecao;
        }

        String[] itens = textoSelecao.split(";");

        for (String item : itens) {

            Musica m = new Musica();

            String semNumero = item.trim().replaceAll("^\\d+\\)\\s*", "");
            String[] campos = semNumero.split("~", -1);

            if (campos.length >= 4) {

                m.setNome(campos[0].trim());
                m.setArtista(campos[1].trim());
                m.setTom((campos[2].trim()));

                try {

                    m.setBpm(Integer.parseInt(campos[3].trim()));
                } catch (NumberFormatException e) {

                    throw new BpmInvalidoException("BPM corrompido na linha: " + linhaOriginal);
                }

                selecao.add(m);
            }
        }

        return selecao;
    }

    private void reescreverArquivo(List<Escala> escala) throws IOException {

        File arquivo = Arquivo.getArquivoEscala();

        try (FileWriter fw = new FileWriter(arquivo);
                PrintWriter pw = new PrintWriter(fw)) {

            int novoID = 1;

            for (Escala nova : escala) {

                String delimitada = formatarLinha(novoID, nova);

                pw.println(delimitada);
                novoID++;
            }
        }
    }

    private String formatarLinha(int id, Escala escala) {

        StringBuilder bandaStr = new StringBuilder();
        List<Voluntario> voluntarios = escala.getBanda();

        for (int i = 0; i < voluntarios.size(); i++) {

            Voluntario v = voluntarios.get(i);

            if (i > 0) {

                bandaStr.append(";");
            }

            bandaStr.append(i + 1).append(") ")
                    .append(v.getNome()).append("~")
                    .append(v.getFuncao());
        }

        StringBuilder selecaoStr = new StringBuilder();
        List<Musica> repertorio = escala.getSelecao();

        for (int i = 0; i < repertorio.size(); i++) {

            Musica m = repertorio.get(i);

            if (i > 0) {

                selecaoStr.append(";");
            }

            selecaoStr.append(i + 1).append(") ")
                    .append(m.getNome()).append("~")
                    .append(m.getArtista()).append("~")
                    .append(m.getTom()).append("~")
                    .append(m.getBpm());
        }

        String dataFormatada = escala.getData().format(FORMATO_DATA);
        String horaFormatada = escala.getHorario().format(FORMATO_HORA);

        return id + "|"
                + escala.getTipoCulto() + "|"
                + dataFormatada + "|"
                + horaFormatada + "|"
                + bandaStr + "|"
                + selecaoStr;
    }
}