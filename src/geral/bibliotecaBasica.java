package geral;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static cliente.bibliotecaCliente.*;

public class bibliotecaBasica {

    public static void imprimirFicheiros(String caminho) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            System.out.println(linha);
        }
    }


    /**
     * Função que conta o numero de linhas de um ficheiro
     * 
     * @param caminho
     * @return contadoeLinhas
     * @throws FileNotFoundException
     */
    public static int contarLinhasFicheiros(String caminho) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int numeroLinhas = 0;

        while (sc.hasNextLine()) {
            numeroLinhas++;
            sc.nextLine();
        }

        return numeroLinhas;
    }

    public static int contarColunasFicheiros(String caminho, String separador) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        String cabecalho = sc.nextLine();
        String[] cabecalhoSeparado = cabecalho.split(separador);

        return cabecalhoSeparado.length;
    }

}
