package admin;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import static geral.bibliotecaBasica.*;

public class funcaoEstatisticas {

    /**
         * Função que permite mostrar as estatísticas gerais de vendas
         *
         * @throws FileNotFoundException
         */
        public static void imprimirEstatisticas() throws FileNotFoundException {
            double bilhetesVendidos = 0;
            double receitaTotal = 0;
            double mediaBilhete = 0;

            File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_Bilhetes.csv");
            Scanner sc = new Scanner(ficheiro);

            sc.nextLine(); // Avançar o cabeçalho

            while (sc.hasNextLine()) {
                String linhaAtual = sc.nextLine();
                String[] elementosLinha = linhaAtual.split(";");

                bilhetesVendidos = contarLinhasFicheiros("GrandeEcra_Ficheiros/GrandeEcra_Bilhetes.csv") - 1;
                receitaTotal += Double.parseDouble(elementosLinha[10]);
                mediaBilhete = (receitaTotal / (contarLinhasFicheiros("GrandeEcra_Ficheiros/GrandeEcra_Bilhetes.csv") - 1));

            }

            System.out.println("Total de bilhetes vendidos: " + bilhetesVendidos);
            System.out.println("Receita total: " + receitaTotal + " EUR");
            System.out.println("Valor medio por bilhete: " + mediaBilhete);

            sc.close();
        }


    /**
         * Função que permite consultar a receita por sala
         *
         * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
         */
        public static void receitaSala() throws FileNotFoundException {
            double bilhetesSalaMar = 0;
            double receitaSalaMar = 0;

            double bilhetesSalaSol = 0;
            double receitaSalaSol = 0;

            double bilhetesSalaTerra = 0;
            double receitaSalaTerra = 0;

            File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_Bilhetes.csv");
            Scanner sc = new Scanner(ficheiro);

            while (sc.hasNextLine()) {
                String linhaAtual = sc.nextLine();
                String[] elementosLinha = linhaAtual.split(";");

                if (elementosLinha[6].equals("Mar")) {
                    receitaSalaMar += Double.parseDouble(elementosLinha[10]);
                    bilhetesSalaMar++;
                }

                if (elementosLinha[6].equals("Sol")) {
                    receitaSalaSol += Double.parseDouble(elementosLinha[10]);
                    bilhetesSalaSol++;
                }

                if (elementosLinha[6].equals("Terra")) {
                    receitaSalaTerra += Double.parseDouble(elementosLinha[10]);
                    bilhetesSalaTerra++;
                }

            }

            System.out.println("==============================================================================\n");
            System.out.println("GRANDEECRA | RECEITA POR SALA\n");
            System.out.println("==============================================================================\n");
            System.out.println("Sala                 Bilhetes              Receitas (EUR)");
            System.out.println("------------------------------------------------------------------------------");
            System.out.println("Sala Mar                " + bilhetesSalaMar + "             " + receitaSalaMar);
            System.out.println("Sala Sol                " + bilhetesSalaSol + "             " + receitaSalaSol);
            System.out.println("Sala Terra              " + bilhetesSalaTerra + "             " + receitaSalaTerra);
            System.out.println("------------------------------------------------------------------------------");

            sc.close();
        }


    /**
         * Função que permite consultar a receita de um filme específico
         *
         * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
         */
        public static void receitaFilme() throws FileNotFoundException {

            double bilhetesVendidos = 0;
            double receitaTotal = 0;

            System.out.println("==============================================================================\n");
            System.out.println("GRANDEECRA | RECEITA POR FILME\n");
            System.out.println("==============================================================================\n");
            System.out.print("Título do filme: ");
            String nomeFilme = input.nextLine();

            File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_Bilhetes.csv");
            Scanner sc = new Scanner(ficheiro);

            while (sc.hasNextLine()) {
                String linhaAtual = sc.nextLine();
                String[] elementosLinha = linhaAtual.split(";");

                if (elementosLinha[5].equals(nomeFilme)) {
                    receitaTotal += Double.parseDouble(elementosLinha[10]);
                    bilhetesVendidos++;
                }
            }

            System.out.println("------------------------------------------------------------------------------");
            System.out.println("Filme                    : " + nomeFilme);
            System.out.println("Bilhetes vendido         : " + bilhetesVendidos);
            System.out.println("Receita total            : " + receitaTotal);
            System.out.println("------------------------------------------------------------------------------");
            
            sc.close();
        }
}
