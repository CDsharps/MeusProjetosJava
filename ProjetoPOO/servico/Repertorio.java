package servico;

import java.util.List;

import excessoes.BpmInvalidoException;
import excessoes.MusicaJaCadastradaException;
import excessoes.TomInvalidoException;
import modelo.Musica;
import persistencia.MusicaDAO;
import java.io.IOException;
import java.util.ArrayList;

public class Repertorio {

    private List<Musica> musicas = new ArrayList<>();
    private MusicaDAO dao = new MusicaDAO();

    public Repertorio() throws IOException, TomInvalidoException, BpmInvalidoException {

        this.musicas = dao.listarMusicas();
    }

    public void adicionarMusica(Musica novaMusica) throws MusicaJaCadastradaException, IOException {

        if (musicaJaExiste(novaMusica.getNome(), novaMusica.getArtista())) {

            throw new MusicaJaCadastradaException("A música \"" + novaMusica.getNome() + "\", de \""
                    + novaMusica.getArtista() + "\" já existe no repertório!");
        }

        dao.salvarMusica(novaMusica);
        musicas.add(novaMusica);
    }

    public boolean removerMusica(Musica musica) throws IOException, TomInvalidoException, BpmInvalidoException {

        for (int i = 0; i < musicas.size(); i++) {

            Musica m = musicas.get(i);

            if (m.getNome().equalsIgnoreCase(musica.getNome())
                    && m.getArtista().equalsIgnoreCase(musica.getArtista())) {

                dao.excluirMusica(i + 1);
                musicas.remove(i);
                return true;
            }
        }

        return false;
    }

    public void atualizarMusica(int id, Musica nova)
            throws IOException, TomInvalidoException, BpmInvalidoException, MusicaJaCadastradaException {

        if (id < 1 || id > musicas.size()) {

            throw new IllegalArgumentException("ID inválido. Deve ser entre 1 e " + musicas.size() + ".");
        }

        for (int i = 0; i < musicas.size(); i++) {

            Musica m = musicas.get(i);

            if (i != id - 1 && m.getNome().equalsIgnoreCase(nova.getNome())
                    && m.getArtista().equalsIgnoreCase(nova.getArtista())) {

                throw new MusicaJaCadastradaException("A música \"" + nova.getNome() + "\", de \""
                        + nova.getArtista() + "\" já existe no repertório!");
            }
        }

        dao.atualizarMusicaParcial(id, nova);
        musicas.set(id - 1, nova);
    }

    public List<Musica> buscar(int criterio, String valor) {

        if (criterio < 1 || criterio > 4) {

            throw new IllegalArgumentException("Critério de busca inexistente. Deve ser entre 1 e 4.");
        }

        if (valor == null || valor.isBlank()) {

            throw new IllegalArgumentException("Digite algo para buscar!");
        }

        String busca = valor.trim();
        List<Musica> encontradas = new ArrayList<>();

        for (Musica m : musicas) {

            if (combina(m, criterio, busca)) {

                encontradas.add(m);
            }
        }

        return encontradas;
    }

    private boolean combina(Musica m, int criterio, String busca) {

        switch (criterio) {

            case 1:
                return m.getNome().toLowerCase().contains(busca.toLowerCase());

            case 2:
                return m.getArtista().toLowerCase().contains(busca.toLowerCase());

            case 3:
                return m.getTom().equalsIgnoreCase(busca);

            case 4:
                return Integer.toString(m.getBpm()).equalsIgnoreCase(busca);

            default:
                return false;
        }
    }

    public boolean musicaJaExiste(String nomeBuscado, String artistaBuscado) {

        for (int i = 0; i < musicas.size(); i++) {

            Musica m = musicas.get(i);

            if (m.getNome().equalsIgnoreCase(nomeBuscado) && m.getArtista().equalsIgnoreCase(artistaBuscado)) {

                return true;
            }
        }

        return false;
    }

    public List<Musica> getMusicas() {

        return new ArrayList<>(musicas);
    }
}