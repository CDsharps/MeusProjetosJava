package servico;

import java.io.IOException;
import java.util.List;

import excessoes.BpmInvalidoException;
import excessoes.TomInvalidoException;

import java.util.ArrayList;
import persistencia.EscalaDAO;
import modelo.Escala;

public class Agenda {

    private List<Escala> escalas = new ArrayList<>();
    private EscalaDAO dao = new EscalaDAO();

    public Agenda() throws IOException, BpmInvalidoException, TomInvalidoException {

        escalas = dao.listaEscalas();
    }

    public void adicionarEscala(Escala nova) throws IOException {

        if (nova == null) {

            throw new IllegalArgumentException("A escala não pode estar vazia");
        }

        if (existeConflitoDataHora(nova, -1)) {

            throw new IllegalArgumentException(
                    "Já existe uma escala cadastrada para essa data e horário!");
        }

        dao.salvarEscala(nova);
        escalas.add(nova);
    }

    public void removerEscala(int id) throws IOException, BpmInvalidoException, TomInvalidoException {

        if (id < 1 || id > escalas.size()) {

            throw new IllegalArgumentException("Escala inexistente!");
        }

        dao.excluirEscala(id);
        escalas.remove(id - 1);
    }

    public void atualizarEscala(int id, Escala atualizada)
            throws IOException, BpmInvalidoException, TomInvalidoException {

        if (id < 1 || id > escalas.size()) {

            throw new IllegalArgumentException("Escala inexistente!");
        }

        if (atualizada == null) {

            throw new IllegalArgumentException("A nova escala não pode ser nula");
        }

        if (existeConflitoDataHora(atualizada, id - 1)) {

            throw new IllegalArgumentException(
                    "Já existe outra escala cadastrada para essa data e horário!");
        }

        dao.atualizarEscala(id, atualizada);
        escalas.set(id - 1, atualizada);
    }

    public Escala buscarPorID(int id) {

        if (id < 1 || id > escalas.size()) {

            throw new IllegalArgumentException("Escala inexistente!");
        }

        return escalas.get(id - 1);
    }

    private boolean existeConflitoDataHora(Escala candidata, int indiceIgnorado) {

        if (candidata.getData() == null || candidata.getHorario() == null) {

            return false;
        }

        for (int i = 0; i < escalas.size(); i++) {

            if (i == indiceIgnorado) {

                continue;
            }

            Escala existente = escalas.get(i);

            boolean mesmaData = candidata.getData().equals(existente.getData());
            boolean mesmoHorario = candidata.getHorario().equals(existente.getHorario());

            if (mesmaData && mesmoHorario) {

                return true;
            }
        }

        return false;
    }

    public List<Escala> getEscalas() {

        return new ArrayList<>(escalas);
    }
}