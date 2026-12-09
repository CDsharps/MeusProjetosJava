package servico;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import excessoes.VoluntarioJaCadastradoException;
import modelo.CargoLouvor;
import modelo.Voluntario;
import persistencia.VoluntarioDAO;

public class Banda {

    private List<Voluntario> voluntarios = new ArrayList<>();
    private VoluntarioDAO dao = new VoluntarioDAO();

    public Banda() throws IOException {

        this.voluntarios = dao.listarVoluntarios();
    }

    public void adicionarVoluntario(Voluntario novo) throws IOException, VoluntarioJaCadastradoException {

        if (voluntarioJaExiste(novo.getTelefone())) {

            throw new VoluntarioJaCadastradoException(
                    "Já existe um voluntário(a) cadastrado(a) com esse telefone!");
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

    public void atualizarVoluntario(int id, Voluntario novo) throws IOException, VoluntarioJaCadastradoException {

        if (id < 1 || id > voluntarios.size()) {

            throw new IllegalArgumentException("Voluntário inexistente!");
        }

        if (existeOutro(novo.getTelefone(), id - 1)) {

            throw new VoluntarioJaCadastradoException(
                    "Já existe um voluntário(a) cadastrado(a) com esse telefone!");
        }

        dao.atualizarVoluntario(id, novo);
        voluntarios.set(id - 1, novo);
    }

    public List<Voluntario> buscar(int criterio, String valor) {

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
                int numeroCargo = Integer.parseInt(busca);
                return v.getFuncao() == CargoLouvor.porNumero(numeroCargo);

            case 3: {

                String digitosBusca = busca.replaceAll("\\D", "");

                return !digitosBusca.isEmpty()
                        && v.getTelefone().replaceAll("\\D", "").contains(digitosBusca);
            }

            default:
                return false;
        }
    }

    private boolean voluntarioJaExiste(String telefoneBuscado) {

        return existeOutro(telefoneBuscado, -1);
    }

    private boolean existeOutro(String telefoneBuscado, int posicaoIgnorada) {

        String digitosBuscados = telefoneBuscado.replaceAll("\\D", "");

        for (int i = 0; i < voluntarios.size(); i++) {

            if(i == posicaoIgnorada) {

                continue;
            }

            Voluntario v = voluntarios.get(i);
            String digitos = v.getTelefone().replaceAll("\\D", "");

            if (!digitosBuscados.isEmpty() && digitos.equals(digitosBuscados)) {

                return true;
            }

        }

        return false;
    }

    public List<Voluntario> getVoluntarios() {

        return new ArrayList<>(voluntarios);
    }
}