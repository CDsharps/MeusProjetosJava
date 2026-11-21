package modelo;

public enum TipoCulto {

    CULTO_DE_DOMINGO("Culto da família"),
    CULTO_DOS_VAROES("Culto dos varões"),
    CULTO_DAS_SENHORAS("Culto das senhoras"),
    CULTO_DOS_JOVENS("Culto dos jovens"),
    CULTO_DE_TERÇA("Estudo Bíblico"),
    CULTO_DE_QUINTA("Culto de Libertação"),
    CULTO_DE_SABADO("Culto de adolescentes");
    
    private String descriçao;

    private static final TipoCulto[] OPCOES = values();
    
    TipoCulto(String descriçao) {

        this.descriçao = descriçao;
    }

    public String getDescriçao() {

        return descriçao;
    }

    public static TipoCulto[] getOpcoes() {

        return OPCOES.clone();
    }

    public static TipoCulto porNumero(int numero) {

        if(numero < 1 || numero > OPCOES.length) {

            throw new IllegalArgumentException("Tipo de Culto inexistente.");
        }

        return OPCOES[numero - 1];
    }
}