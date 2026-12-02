package admin;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class funcoesTopFilmes {

    /**
     * Conta os bilhetes registados no ficheiro.
     *
     * @param ficheiro ficheiro CSV que contém os bilhetes
     * @return número de bilhetes registados, sem contar o cabeçalho
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static int contarBilhetes(File ficheiro) throws FileNotFoundException {

        Scanner sc = new Scanner(ficheiro);

        sc.nextLine(); // Ignorar cabeçalho

        int totalBilhetes = 0;

        while (sc.hasNextLine()) {
            sc.nextLine();
            totalBilhetes++;
        }

        sc.close();

        return totalBilhetes;
    }


    /**
     * Função que agrupa os bilhetes por filme e calcula a quantidade de bilhetes e a receita de cada filme.
     *
     * @param ficheiro ficheiro CSV que contém os bilhetes
     * @param filmes array onde são guardados os títulos dos filmes
     * @param quantidadeBilhetes array onde são guardadas as quantidades de bilhetes por filme
     * @param receitas array onde são guardadas as receitas por filme
     * @return quantidade de filmes distintos encontrados
     * @throws FileNotFoundException se o ficheiro não existir
     */
    public static int agruparFilmes(File ficheiro, String[] filmes,
        int[] quantidadeBilhetes, double[] receitas) throws FileNotFoundException {

        Scanner sc = new Scanner(ficheiro);

        sc.nextLine(); // Ignorar cabeçalho

        int quantidadeFilmes = 0;

        while (sc.hasNextLine()) {

            String linhaAtual = sc.nextLine();
            String[] elementosLinha = linhaAtual.split(";");

            String filme = elementosLinha[5];
            double valor = Double.parseDouble(elementosLinha[10]);

            int posicao = -1;

            for (int i = 0; i < quantidadeFilmes; i++) {

                if (filmes[i].equalsIgnoreCase(filme)) {
                    posicao = i;
                    break;
                }
            }

            if (posicao != -1) {

                quantidadeBilhetes[posicao]++;
                receitas[posicao] += valor;

            } else {

                filmes[quantidadeFilmes] = filme;
                quantidadeBilhetes[quantidadeFilmes] = 1;
                receitas[quantidadeFilmes] = valor;

                quantidadeFilmes++;
            }
        }

        sc.close();

        return quantidadeFilmes;
    }

    
    /**
     * Função que ordena os filmes por receita decrescente e, em caso de empate, por título crescente.
     * Reorganiza também as quantidades de bilhetes para manter os dados de cada filme juntos.
     *
     * @param filmes array com os títulos dos filmes
     * @param quantidadeBilhetes array com a quantidade de bilhetes vendidos por filme
     * @param receitas array com a receita de cada filme
     * @param quantidadeFilmes número de filmes a ordenar
     */
    public static void ordenarFilmes(String[] filmes,
        int[] quantidadeBilhetes, double[] receitas, int quantidadeFilmes) {

        for (int i = 0; i < quantidadeFilmes - 1; i++) {

            for (int j = i + 1; j < quantidadeFilmes; j++) {

                if (receitas[j] > receitas[i] ||
                        (receitas[j] == receitas[i] &&
                                filmes[j].compareToIgnoreCase(filmes[i]) < 0)) {

                    double receitaTemp = receitas[i];
                    receitas[i] = receitas[j];
                    receitas[j] = receitaTemp;

                    String filmeTemp = filmes[i];
                    filmes[i] = filmes[j];
                    filmes[j] = filmeTemp;

                    int bilhetesTemp = quantidadeBilhetes[i];
                    quantidadeBilhetes[i] = quantidadeBilhetes[j];
                    quantidadeBilhetes[j] = bilhetesTemp;
                }
            }
        }
    }


    /**
     * Função que apresenta até três filmes com maior receita, incluindo bilhetes vendidos e receita total.
     *
     * @param filmes array ordenado com os títulos dos filmes
     * @param quantidadeBilhetes array com a quantidade de bilhetes vendidos por filme
     * @param receitas array com a receita de cada filme
     * @param quantidadeFilmes número de filmes disponíveis
     */
    public static void apresentarTop3(String[] filmes,
        int[] quantidadeBilhetes, double[] receitas, int quantidadeFilmes) {

        int limite = quantidadeFilmes;

        if (limite > 3) {
            limite = 3;
        }

        System.out.println("\nGRANDEECRA | TOP 3 FILMES COM MAIOR RECEITA\n");
        System.out.println("Filme | Bilhetes vendidos | Receita total");
        System.out.println("------------------------------------------------");

        for (int i = 0; i < limite; i++) {

            System.out.println((i + 1) + ". " + filmes[i]
                    + " | " + quantidadeBilhetes[i] + " bilhetes"
                    + " | " + receitas[i] + " EUR");
        }
    }


    /**
     * Função que coordena a leitura dos bilhetes, o cálculo das receitas, a ordenação e a apresentação do top 3.
     *
     * @throws FileNotFoundException se o ficheiro de bilhetes não existir
     */
    public static void topFilmes() throws FileNotFoundException {

        File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_Bilhetes.csv");

        int totalBilhetes = contarBilhetes(ficheiro);

        String[] filmes = new String[totalBilhetes];
        int[] quantidadeBilhetes = new int[totalBilhetes];
        double[] receitas = new double[totalBilhetes];

        int quantidadeFilmes = agruparFilmes(ficheiro, filmes, quantidadeBilhetes, receitas);

        ordenarFilmes(filmes, quantidadeBilhetes, receitas, quantidadeFilmes);

        apresentarTop3(filmes, quantidadeBilhetes, receitas, quantidadeFilmes);
    }
}
