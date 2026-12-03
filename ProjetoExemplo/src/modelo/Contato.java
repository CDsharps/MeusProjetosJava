package modelo;

import java.io.Serializable;
import java.util.List;

public class Contato implements Serializable {
	private int id;
	private String nome;
	private String telefone;
	private String email;
	private List<Endereco> enderecos;

	public void adicionarEndereco(Endereco endereco) {
		if (endereco != null && !enderecos.contains(endereco)) {
			enderecos.add(endereco);
		}
	}

	public Endereco buscarEndereco(int i) {
		Endereco endereco = enderecos.get(i);
		return endereco;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<Endereco> getEnderecos() {
		return enderecos;
	}

	public void setEnderecos(List<Endereco> enderecos) {
		this.enderecos = enderecos;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Contato [id=" + id + ", nome=" + nome + ", telefone=" + telefone + ", email=" + email + ", enderecos="
				+ enderecos + "]";
	}
}