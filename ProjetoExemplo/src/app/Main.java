package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import modelo.Contato;
import modelo.Compromisso;
import modelo.Endereco;
import persistencia.Arquivos;
import persistencia.ContatoDao;

public class Main {

	public static void main(String[] args) {
		int opcao, opcao2;
		Scanner sc = new Scanner(System.in);
		do {
			menuPrincipal();
			opcao = sc.nextInt();
			switch (opcao) {
				case 1:// contatos
					controllerContato();
					break;
				case 2: // COMPROMISSO
					// controllerCompromisso();
					break;
				case 3:// Resetar ou inicializar a agenda
					Arquivos.resetarInicializarAgenda();
					break;
				case 4:// Saída
					System.out.println("Saindo...");
					break;
				default:
					System.out.println("Opção inválida! ");
			}
		} while (opcao != 4);

	}

	private static void controllerContato() {
		Scanner sc = new Scanner(System.in);
		int opcao2;
		do {
			System.out.println("CONTATOS");
			menuSecundario();
			opcao2 = sc.nextInt();
			switch (opcao2) {
				case 1:// cadastrar
					Contato contato = preencheContato();
					if (ContatoDao.salvar(contato)) {
						Arquivos.incrementaId("contatos");
						System.out.println("Contato salvo com sucesso!");
					} else
						System.out.println("Falha ao salvar o contato!");
					break;
				case 2:// listar
					List<Contato> contatos = ContatoDao.listar();
					imprimeContatos(contatos);
				case 3:// buscar
				case 4:// atualizar
				case 5:// deletar
				case 6:// voltar
					break;
				default:
					System.out.println("Opção inválida!");

			}
		} while (opcao2 != 6);
	}// fim controllerContato

	private static void imprimeContatos(List<Contato> contatos) {
		for (Contato c : contatos) {
			System.out.println(c.toString());
		}

	}

	private static Contato preencheContato() {
		Scanner sc = new Scanner(System.in);
		Contato c = new Contato();

		int idContato = Arquivos.lerId("contatos");// puxa automático
		idContato++;
		c.setId(idContato); // arrumar
		System.out.print("Nome: ");
		c.setNome(sc.nextLine());
		System.out.print("Telefone: ");
		c.setTelefone(sc.nextLine());
		System.out.print("Email: ");
		c.setEmail(sc.next());

		System.out.println("Endereços do contato: ");
		char opcao = 's';
		c.setEnderecos(new ArrayList<Endereco>());// criando lista vazia de enderecos
		do {
			Endereco e = new Endereco();
			System.out.print("Rua: ");
			sc.nextLine();
			e.setRua(sc.nextLine());
			System.out.print("Número: ");
			e.setNumero(sc.nextInt());
			sc.nextLine();// consumindo o enter do inteiro digitado anteriormente
			System.out.print("Bairro: ");
			e.setBairro(sc.nextLine());
			c.adicionarEndereco(e);
			System.out.print("Informar mais um endereço? (s/n): ");
			opcao = sc.next().charAt(0);
		} while (opcao != 'n');

		return c;// retorna o contato c preenchido
	}

	private static Compromisso preencheCompromisso() {

		Scanner sc = new Scanner(System.in);
		Compromisso c = new Compromisso();

		

		return c;
	}

	public static void menuPrincipal() {
		System.out.println("------------\n"
				+ "1 - Contatos\n"
				+ "2 - Compromissos\n"
				+ "3 - Resetar\n"
				+ "4 - Sair");
	}

	public static void menuSecundario() {
		System.out.println("-------------\n"
				+ "1 - Cadastrar\n"
				+ "2 - Listar\n"
				+ "3 - Buscar \n"
				+ "4 - Atualizar\n"
				+ "5 - Deletar\n"
				+ "6 - Voltar");
	}
}
