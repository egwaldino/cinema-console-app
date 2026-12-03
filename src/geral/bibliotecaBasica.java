package geral;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class bibliotecaBasica {

    /**
     * Scanner global para ser utilizado em todas as classes
     */
    //public static Scanner input = new Scanner(System.in);


    /**
     Função que escreve, num ficheiro, algum conteúdo*
     @param caminho  Caminho para o ficheiro a ser escrito
     @param conteudo Conteúdo que queremos escrever
     @throws FileNotFoundException Se o ficheiro existir apaga e escreve de novo | Se o ficheiro não existir, cria um novo*/
    public static void escreverFicheiro(String caminho, String conteudo) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        PrintWriter pw = new PrintWriter(ficheiro);

        pw.println(conteudo);

        pw.close();
    }


    /**
     * Função que lê um ficheiro matriz e retorna o seu conteúdo
     * @param caminho Caminho para o ficheiro a ser lido
     * @param separador Separador a ser utilizado
     * @return matrizMapaSala Matriz com o conteúdo do ficheiro
     * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
     */
    public static String[][] lerMatrizFicheiro(String caminho, String separador) throws FileNotFoundException {

        int numeroLinhasFicheiro = contarLinhasFicheiros(caminho);
        int numeroColunasFicheiro = contarColunasFicheiros(caminho, separador);

        String[][] matrizMapaSala = new String[numeroLinhasFicheiro][numeroColunasFicheiro];

        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int linhaPreencher = 0;

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            String[] linhaSeparada = linhaAtual.split(separador);

            for (int i = 0; i < linhaSeparada.length; i++) {
                matrizMapaSala[linhaPreencher][i] = linhaSeparada[i];
            }

            linhaPreencher++;
        }

        sc.close();
        return matrizMapaSala;
    }


    /**
     * Função que escreve uma matriz num ficheiro
     * @param caminhoFicheiro Caminho para o ficheiro a ser escrito
     * @param matriz Matriz a ser escrita
     * @param separador Separador a ser utilizado
     * @throws FileNotFoundException Se o ficheiro existir apaga e escreve de novo | Se o ficheiro não existir, cria um novo
     */
    public static void escreverMatrizFicheiro(String caminhoFicheiro, String[][] matriz, String separador) throws FileNotFoundException {

        File ficheiro = new File(caminhoFicheiro);
        PrintWriter printWriter = new PrintWriter(ficheiro);

        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {

                printWriter.print(matriz[linha][coluna]);

                if (coluna < matriz[linha].length - 1) {
                    printWriter.print(separador);
                }
            }

            printWriter.println();
        }
        printWriter.close();
    }


    /**
     * Função que lê um ficheiro e retorna o seu conteúdo
     * @param caminho Caminho para o ficheiro a ser lido
     * @return conteudo Conteúdo do ficheiro
     * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
     */
    public static void imprimirFicheiros(String caminho) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            System.out.println(linha);
        }

        sc.close();
    }


    /**
     * Função que conta o número de linhas de um ficheiro e retorna esse valor
     * @param caminho Caminho para o ficheiro a ser lido
     * @return numeroLinhas Número de linhas do ficheiro
     * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
     */
    public static int contarLinhasFicheiros(String caminho) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int numeroLinhas = 0;

        while (sc.hasNextLine()) {
            numeroLinhas++;
            sc.nextLine();
        }

        sc.close();
        return numeroLinhas;
    }


    /**
     * Função que conta o número de colunas de um ficheiro e retorna esse valor
     * @param caminho Caminho para o ficheiro a ser lido
     * @param separador Separador utilizado no ficheiro
     * @return numeroColunas Número de colunas do ficheiro
     * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
     */
    public static int contarColunasFicheiros(String caminho, String separador) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        String cabecalho = sc.nextLine();
        String[] cabecalhoSeparado = cabecalho.split(separador);

        sc.close();
        return cabecalhoSeparado.length;
    }


    /**
     * Função que imprime uma lista de letras do alfabeto com base no número fornecido.
     * @param numero O índice da letra a ser impressa (0 para 'A', 1 para 'B', etc.).
     */
    public static void imprimirListaAlfabetica(int numero) {
        String[] lista = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R",
                "S", "T", "U", "V", "W", "X", "Y", "Z"};

        System.out.print(lista[numero] + "   ");
    }

    public static int obterIndiceFila(String fila) {
        String[] lista = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R",
                "S", "T", "U", "V", "W", "X", "Y", "Z"};

        for (int i = 0; i < lista.length; i++) {
            if (lista[i].equalsIgnoreCase(fila)) {
                return i;
            }
        }

        // Retorna -1 se a fila não for encontrada
        return -1;
    }

    public static void copywrite(String caminhoFicheiro) throws FileNotFoundException {
        imprimirFicheiros(caminhoFicheiro);
    }

    /**
     * Função destinada para a consulta de ficheiros
     *
     * @param caminho
     * @throws FileNotFoundException
     */
    public static void consultarFicheiros(String caminho) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            System.out.println(linha);
        }
        sc.close();
    }

}

