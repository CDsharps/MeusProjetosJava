package modelo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;
import servico.Repertorio;

public class Escala {

    private LocalDate data;
    private LocalTime horario;
    private List<Repertorio> selecao = new ArrayList<>();
    private List<Voluntario> banda = new ArrayList<>();

    public Escala() {
    }

    public Escala(LocalDate data, LocalTime horario, List<Repertorio> selecao, List<Voluntario> banda) {

        setData(data);
        setHorario(horario);
        setSelecao(selecao);
        setBanda(banda);
    }

    public LocalDate getData() {

        return data;
    }

    public void setData(LocalDate data) {

        setData(data, false);
    }

    public void setData(LocalDate data, boolean bloqueiaPassado) {

        if (data == null) {

            throw new IllegalArgumentException("Digite algo no campo da Data.");
        }

        if (bloqueiaPassado && data.isBefore(LocalDate.now())) {

            throw new IllegalArgumentException("A data não pode ser no passado.");
        }

        this.data = data;
    }

    public LocalTime getHorario() {

        return horario;
    }

    public void setHorario(LocalTime horario) {

        this.horario = horario;
    }

    public List<Repertorio> getSelecao() {

        return selecao;
    }

    public void setSelecao(List<Repertorio> selecao) {

        this.selecao = selecao;
    }

    public List<Voluntario> getBanda() {

        return banda;
    }

    public void setBanda(List<Voluntario> banda) {

        this.banda = banda;
    }
}