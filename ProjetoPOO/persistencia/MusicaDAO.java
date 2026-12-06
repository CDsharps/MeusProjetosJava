package persistencia;

import modelo.Musica;

import excessoes.BpmInvalidoException;
import excessoes.TomInvalidoException;

import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

public class MusicaDAO {

    public void salvarMusica(Musica musica) throws IOException {

        File arquivo = Arquivo.getArquivoRepertorio();

        int proximoId = gerarProximoId(arquivo);

        try (FileWriter fw = new FileWriter(arquivo, true);
                PrintWriter pw = new PrintWriter(fw)) {

            String delimitada = formatarLinha(proximoId, musica);

            pw.println(delimitada);
            System.out.println("\nMúsica salva com sucesso!");
        }
    }

    public void excluirMusica(int ID) throws TomInvalidoException, BpmInvalidoException, IOException {

        List<Musica> musicas = listarMusicas();

        if (ID > 0 && ID <= musicas.size()) {

            musicas.remove(ID - 1);
            reescreverArquivo(musicas);
        }
    }

    public List<Musica> listarMusicas() throws TomInvalidoException, BpmInvalidoException, IOException {

        List<Musica> musicas = new ArrayList<>();
        File arquivo = Arquivo.getArquivoRepertorio();

        if (!arquivo.exists()) {

            return musicas;
        }

        try (BufferedReader leia = new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = leia.readLine()) != null) {

                if (linha.isBlank()) {

                    continue;
                }

                String[] partes = linha.split(";", -1);

                if (partes.length >= 6) {

                    String nome = partes[1].trim();
                    String artista = partes[2].trim();
                    String tom = partes[3].trim();
                    int bpm;

                    try {

                        bpm = Integer.parseInt(partes[4].trim());
                    } catch (NumberFormatException e) {
                        
                        throw new BpmInvalidoException("BPM corrompido na linha: " + linha);
                    }

                    String url = partes[5].trim();

                    Musica musica = new Musica(nome, artista, tom, bpm, url);
                    musicas.add(musica);
                }
            }
        }

        return musicas;
    }

    public void atualizarMusicaParcial(int IdAlvo, Musica musicaAtualizada)
            throws TomInvalidoException, BpmInvalidoException, IOException {

        if (musicaAtualizada == null) {

            throw new IllegalArgumentException("Digite algo para modificar.");
        }

        List<Musica> musicas = listarMusicas();

        if (IdAlvo > 0 && IdAlvo <= musicas.size()) {

            Musica musica = musicas.get(IdAlvo - 1);

            if (musicaAtualizada.getNome() != null && !musicaAtualizada.getNome().isBlank())
                musica.setNome(musicaAtualizada.getNome());
            if (musicaAtualizada.getArtista() != null && !musicaAtualizada.getArtista().isBlank())
                musica.setArtista(musicaAtualizada.getArtista());
            if (musicaAtualizada.getTom() != null && !musicaAtualizada.getTom().isBlank())
                musica.setTom(musicaAtualizada.getTom());
            if (musicaAtualizada.getBpm() > 0)
                musica.setBpm(musicaAtualizada.getBpm());
            if (musicaAtualizada.getUrlCifra() != null && !musicaAtualizada.getUrlCifra().isBlank())
                musica.setUrlCifra(musicaAtualizada.getUrlCifra());
        } else {

            throw new IllegalArgumentException("Música não existente!!");
        }

        reescreverArquivo(musicas);
    }

    private void reescreverArquivo(List<Musica> musicas) throws IOException {

        File arquivo = Arquivo.getArquivoRepertorio();

        try (FileWriter fw = new FileWriter(arquivo, false);
                PrintWriter pw = new PrintWriter(fw)) {

            int novoID = 1;

            for (Musica nova : musicas) {

                String delimitada = formatarLinha(novoID, nova);

                pw.println(delimitada);
                novoID++;
            }
        }
    }

    private String formatarLinha(int novoID, Musica nova) {

        return novoID + ";" +
                nova.getNome() + ";" +
                nova.getArtista() + ";" +
                nova.getTom() + ";" +
                nova.getBpm() + ";" +
                nova.getUrlCifra();
    }

    private int gerarProximoId(File arquivo) throws IOException {

        if (!arquivo.exists()) {

            return 1;
        }

        int contador = 0;

        try (BufferedReader leia = new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = leia.readLine()) != null) {

                if (linha.isBlank()) {

                    continue;
                }

                contador++;
            }
        }

        return contador + 1;
    }
}