package modelo;

public class Voluntario {

    private String nome;
    private CargoLouvor funcao;
    private String telefone;

    public Voluntario() {
    }

    public Voluntario(String nome, CargoLouvor funcao, String telefone) {

        setNome(nome);
        setFuncao(funcao);
        setTelefone(telefone);
    }

    public String getNome() {

        return nome;
    }

    public void setNome(String nome) {

        if (nome == null || nome.isBlank()) {

            throw new IllegalArgumentException("Digite algo no campo do nome!");
        }

        if (nome.contains(";")) {

            throw new IllegalArgumentException("O nome não pode conter \";\".");
        }

        this.nome = nome;
    }

    public CargoLouvor getFuncao() {

        return funcao;
    }

    public void setFuncao(CargoLouvor funcao) {

        if (funcao == null) {

            throw new IllegalArgumentException("Digite algo no campo da função!");
        }

        this.funcao = funcao;
    }

    public String getTelefone() {

        return telefone;
    }

    public void setTelefone(String telefone) {

        if (telefone == null || telefone.isBlank()) {

            throw new IllegalArgumentException("Digite algo no campo do telefone!");
        }

        if (telefone.contains(";")) {

            throw new IllegalArgumentException("O telefone não pode conter \";\".");
        }

        String numero = telefone.replaceAll("\\D", "");

        if (numero.length() != 11) {

            throw new IllegalArgumentException("Telefone Inválido! Deve conter exatamente 11 dígitos!");
        }

        this.telefone = telefone;
    }
}