package modelo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;

public class Escala {

    private LocalDate data;
    private LocalTime horario;
    private List<Musica> selecao = new ArrayList<>();
    private List<Voluntario> banda = new ArrayList<>();

    public Escala() {
    }

    public Escala(LocalDate data, LocalTime horario, List<Musica> selecao, List<Voluntario> banda) {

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

        setHorario(horario, this.data);
    }

    public void setHorario(LocalTime horario, LocalDate data) {

        if (horario == null) {

            throw new IllegalArgumentException("Digite algo no campo do Horário.");
        }

        if (data == null) {

            throw new IllegalArgumentException("Digite algo no campo da Data.");
        }

        if (data.isEqual(LocalDate.now()) && horario.isBefore(LocalTime.now())) {

            throw new IllegalArgumentException("O horário não pode ser no passado.");
        }

        this.horario = horario;
    }

    public List<Musica> getSelecao() {

        return new ArrayList<>(selecao);
    }

    public void setSelecao(List<Musica> selecao) {

        if (selecao == null) {

            throw new IllegalArgumentException("Seleção de músicas não pode estar vazia.");
        }

        this.selecao = new ArrayList<>(selecao);
    }

    public List<Voluntario> getBanda() {

        return new ArrayList<>(banda);
    }

    public void setBanda(List<Voluntario> banda) {

        if (banda == null) {

            throw new IllegalArgumentException("Banda não pode estar vazia.");
        }

        this.banda = new ArrayList<>(banda);
    }
}