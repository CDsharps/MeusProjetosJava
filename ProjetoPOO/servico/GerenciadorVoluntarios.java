package servico;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import modelo.Voluntario;
import persistencia.VoluntarioDAO;

public class GerenciadorVoluntarios {

    private List<Voluntario> voluntarios = new ArrayList<>();
    private VoluntarioDAO dao = new VoluntarioDAO();

    public GerenciadorVoluntarios() throws IOException {

        this.voluntarios = dao.listarVoluntarios();
    }

    public void adicionarVoluntario(Voluntario novo) throws IOException {

        if (voluntarioJaExiste(novo.getNome(), novo.getTelefone())) {

            throw new IllegalArgumentException(
                    "\"" + novo.getNome() + "\" já está cadastrado(a) com esse telefone!");
        }

        dao.salvarVoluntario(novo);
        voluntarios.add(novo);
    }

    public void removerVoluntario(int id) throws IOException {

        if (id < 1 || id > voluntarios.size()) {

            throw new IllegalArgumentException("Voluntário inexistente!");
        }

        dao.excluirVoluntario(id);
        voluntarios.remove(id - 1);
    }

    public void atualizarVoluntario(int id, Voluntario novo) throws IOException {

        if (id < 1 || id > voluntarios.size()) {

            throw new IllegalArgumentException("Voluntário inexistente!");
        }

        if (existeOutro(novo.getNome(), novo.getTelefone(), id - 1)) {

            throw new IllegalArgumentException(
                    "\"" + novo.getNome() + "\" já está cadastrado(a) com esse telefone!");
        }

        dao.atualizarVoluntario(id, novo);
        voluntarios.set(id - 1, novo);
    }

    public List<Voluntario> buscar(int criterio, String valor) {

        if (criterio < 1 || criterio > 3) {

            throw new IllegalArgumentException("Critério de busca inexistente. Deve ser entre 1 e 3.");
        }

        if (valor == null || valor.isBlank()) {

            throw new IllegalArgumentException("Digite algo para buscar!");
        }

        String busca = valor.trim();
        List<Voluntario> encontrados = new ArrayList<>();

        for (Voluntario v : voluntarios) {

            if (combina(v, criterio, busca)) {

                encontrados.add(v);
            }
        }

        return encontrados;
    }

    private boolean combina(Voluntario v, int criterio, String busca) {

        switch (criterio) {

            case 1:
                return v.getNome().toLowerCase().contains(busca.toLowerCase());

            case 2:
                return v.getFuncao().getDescricao().toLowerCase().contains(busca.toLowerCase());

            case 3: {

                String digitosBusca = busca.replaceAll("\\D", "");

                return !digitosBusca.isEmpty()
                        && v.getTelefone().replaceAll("\\D", "").contains(digitosBusca);
            }

            default:
                return false;
        }
    }

    public boolean voluntarioJaExiste(String nomeBuscado, String telefoneBuscado) {

        return existeOutro(nomeBuscado, telefoneBuscado, -1);
    }

    private boolean existeOutro(String nomeBuscado, String telefoneBuscado, int posicaoIgnorada) {

        String digitosBuscados = telefoneBuscado.replaceAll("\\D", "");

        for (int i = 0; i < voluntarios.size(); i++) {

            Voluntario v = voluntarios.get(i);
            String digitos = v.getTelefone().replaceAll("\\D", "");

            if (i != posicaoIgnorada && v.getNome().equalsIgnoreCase(nomeBuscado)
                    && digitos.equals(digitosBuscados)) {

                return true;
            }
        }

        return false;
    }

    public List<Voluntario> getVoluntarios() {

        return new ArrayList<>(voluntarios);
    }
}