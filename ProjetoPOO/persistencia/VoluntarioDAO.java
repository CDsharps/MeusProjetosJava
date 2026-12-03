package persistencia;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import modelo.CargoLouvor;
import modelo.Voluntario;

public class VoluntarioDAO {

    public void salvarVoluntario(Voluntario voluntario) throws IOException {

        File arquivo = Arquivo.getArquivoVoluntarios();

        int proximoId = gerarProximoId(arquivo);

        try (FileWriter fw = new FileWriter(arquivo, true);
                PrintWriter pw = new PrintWriter(fw)) {

            pw.println(formatarLinha(proximoId, voluntario));
        }
    }

    public void excluirVoluntario(int ID) throws IOException {

        List<Voluntario> voluntarios = listarVoluntarios();

        if (ID > 0 && ID <= voluntarios.size()) {

            voluntarios.remove(ID - 1);
            reescreverArquivo(voluntarios);
        }
    }

    public List<Voluntario> listarVoluntarios() throws IOException {

        List<Voluntario> voluntarios = new ArrayList<>();
        File arquivo = Arquivo.getArquivoVoluntarios();

        if (!arquivo.exists()) {

            return voluntarios;
        }

        try (BufferedReader leia = new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = leia.readLine()) != null) {

                if (linha.isBlank()) {

                    continue;
                }

                String[] partes = linha.split(";", -1);

                if (partes.length >= 4) {

                    String nome = partes[1].trim();
                    CargoLouvor funcao = CargoLouvor.valueOf(partes[2].trim());
                    String telefone = partes[3].trim();

                    voluntarios.add(new Voluntario(nome, funcao, telefone));
                }
            }
        }

        return voluntarios;
    }

    public void atualizarVoluntario(int ID, Voluntario novo) throws IOException {

        List<Voluntario> voluntarios = listarVoluntarios();

        if (ID > 0 && ID <= voluntarios.size()) {

            voluntarios.set(ID - 1, novo);
            reescreverArquivo(voluntarios);
        }
    }

    private void reescreverArquivo(List<Voluntario> voluntarios) throws IOException {

        File arquivo = Arquivo.getArquivoVoluntarios();

        try (FileWriter fw = new FileWriter(arquivo, false);
                PrintWriter pw = new PrintWriter(fw)) {

            int novoID = 1;

            for (Voluntario v : voluntarios) {

                pw.println(formatarLinha(novoID, v));
                novoID++;
            }
        }
    }

    private String formatarLinha(int novoID, Voluntario voluntario) {

        return novoID + ";" + voluntario.getNome() + ";" + voluntario.getFuncao().name() + ";"
                + voluntario.getTelefone();
    }

    private int gerarProximoId(File arquivo) throws IOException {

        if (!arquivo.exists()) {

            return 1;
        }

        int contador = 0;

        try (BufferedReader leia = new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = leia.readLine()) != null) {

                if (linha.isBlank()) {

                    continue;
                }

                contador++;
            }
        }

        return contador + 1;
    }
}