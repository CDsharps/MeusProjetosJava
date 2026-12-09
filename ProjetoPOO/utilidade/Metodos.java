package utilidade;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Metodos {

    public static Scanner sc = new Scanner(System.in);

    public static int lerOpcao() {

        try {

            return Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {

            System.out.println("Opção inválida. Digite um número inteiro.");
            return -1;
        }
    }

    public static int gerarProximoId(File arquivo) throws IOException {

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
