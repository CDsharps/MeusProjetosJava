package modelo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Escala {

    private LocalDate data;
    private LocalTime horario;
    private TipoCulto tipoCulto;
    private List<Musica> selecao = new ArrayList<>();
    private List<Voluntario> banda = new ArrayList<>();

    public Escala() {
    }

    public Escala(LocalDate data, LocalTime horario, TipoCulto tipoCulto,
            List<Musica> selecao, List<Voluntario> banda) {

        setData(data);
        setHorario(horario);
        setTipoCulto(tipoCulto);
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

            throw new IllegalArgumentException("Digite a data antes do Horário.");
        }

        if (data.isEqual(LocalDate.now()) && horario.isBefore(LocalTime.now())) {

            throw new IllegalArgumentException("O horário não pode ser no passado.");
        }

        this.horario = horario;
    }

    public TipoCulto getTipoCulto() {

        return tipoCulto;
    }

    public void setTipoCulto(TipoCulto tipoCulto) {

        if (tipoCulto == null) {

            throw new IllegalArgumentException("Selecione um tipo de culto.");
        }

        this.tipoCulto = tipoCulto;
    }

    public List<Musica> getSelecao() {

        return new ArrayList<>(selecao);
    }

    public void setSelecao(List<Musica> selecao) {

        if (selecao == null || selecao.isEmpty()) {

            throw new IllegalArgumentException("Seleção de músicas não pode estar vazia.");
        }

        this.selecao = new ArrayList<>(selecao);
    }

    public List<Voluntario> getBanda() {

        return new ArrayList<>(banda);
    }

    public void setBanda(List<Voluntario> banda) {

        if (banda == null || banda.isEmpty()) {

            throw new IllegalArgumentException("Banda não pode estar vazia.");
        }

        for (int i = 0; i < banda.size(); i++) {

            for (int j = i + 1; j < banda.size(); j++) {

                Voluntario a = banda.get(i);
                Voluntario b = banda.get(j);

                boolean mesmoNome = a.getNome() != null && b.getNome() != null
                        && a.getNome().equalsIgnoreCase(b.getNome());
                String telA = a.getTelefone() != null ? a.getTelefone().replaceAll("\\D", "") : "";
                String telB = b.getTelefone() != null ? b.getTelefone().replaceAll("\\D", "") : "";
                boolean mesmoTel = !telA.isEmpty() && telA.equals(telB);

                if (mesmoTel || (telA.isEmpty() && telB.isEmpty() && mesmoNome)) {

                    throw new IllegalArgumentException("Não é permitido repetir o mesmo voluntário na banda.");
                }
            }
        }

        this.banda = new ArrayList<>(banda);
    }
}