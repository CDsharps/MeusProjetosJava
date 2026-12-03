package persistencia;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import modelo.Contato;

public class ContatoDao {
	public static boolean salvar(Contato c) {
		try {
			ObjectOutputStream out = new ObjectOutputStream(
					new FileOutputStream(
							Arquivos.raizContatos + c.getId() + ".txt"));
			out.writeObject(c);// grava no arquivo
			out.close();
		} catch (FileNotFoundException e) {
			System.out.println("arquivo não encontrado");
			e.printStackTrace();
			return false;
		} catch (IOException e) {
			System.out.println("Falha ao acessar o arquivo");
			e.printStackTrace();
			return false;
		}
		return true;
	}

	public static List<Contato> listar() {
		List<Contato> contatos = new ArrayList<Contato>();
		File dir = new File(Arquivos.raizContatos); // pasta de contatos
		String[] arquivos = dir.list();
		for (String arquivo : arquivos) {
			Contato c = leArquivoContato(arquivo);
			contatos.add(c);
		}
		return contatos;
	}

	private static Contato leArquivoContato(String arquivo) {
		Contato c = new Contato();
		try {
			ObjectInputStream in = new ObjectInputStream(
					new FileInputStream(Arquivos.raizContatos + arquivo));
			try {
				c = (Contato) in.readObject();
			} catch (ClassNotFoundException e) {
				System.out.println("Classe não encontrada!");
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			System.out.println("Arquivo não encontrado");
			e.printStackTrace();
		} catch (IOException e) {
			System.out.println("Falha ao acessar arquivo");
			e.printStackTrace();
		}
		return c;
	}
	/*
	 * public static boolean deletar() {
	 * 
	 * }
	 * public static boolean atualizar() {
	 * 
	 * }
	 * 
	 * public static Contato buscaPorId(int id) {
	 * 
	 * }
	 */

}
