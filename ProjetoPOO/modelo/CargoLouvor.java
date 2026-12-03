package modelo;

public enum CargoLouvor {

    VOCALISTA("Vocal / Backing Vocal"),
    TECLADISTA("Tecladista / Pianista"),
    VIOLONISTA("Violonista"),
    GUITARRISTA("Guitarrista"),
    BATERISTA("Baterista"),
    BAIXISTA("Baixista"),
    MULTIMIDIA("Projeção e Multimídia");

    private String descricao;

    private static final CargoLouvor[] OPCOES = values();


    CargoLouvor(String descricao) {

        this.descricao = descricao;
    }

    public String getDescricao() {

        return descricao;
    }

    public static CargoLouvor[] getOpcoes() {

        return OPCOES.clone();
    }

    public static CargoLouvor porNumero(int numero) {

        if (numero < 1 || numero > OPCOES.length) {

            throw new IllegalArgumentException("Função inexistente.");
        }

        return OPCOES[numero - 1];
    }
}