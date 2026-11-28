package cliente;

import static geral.bibliotecaBasica.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class bibliotecaCliente {
    public static void novoRegistro() {

        Scanner input = new Scanner(System.in);
        String nome, email, telefone;

        System.out.println("==============================================================================\n");
        System.out.println("GRANDEECRA | NOVO REGISTRO\n");
        System.out.println("==============================================================================\n");

        System.out.print("Nome: ");
        nome = input.nextLine();

        System.out.print("Telefone: ");
        telefone = input.nextLine();

        System.out.print("Email: ");
        email = input.nextLine();

        System.out.println("==============================================================================\n");
        System.out.println("GRANDEECRA | NOVO REGISTRO | Cliente inserido com sucesso\n");
        System.out.println("==============================================================================\n");
        System.out.println("Nome: " + nome);
        System.out.println("Telefone: " + telefone);
        System.out.println("Email: " + email);
        System.out.println("\n==============================================================================\n");
    }

    public static void pesquisarFilmes() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);

        System.out.println("\n==============================================================================");
        System.out.println("GRANDEECRA | PESQUISAR FILMES");
        System.out.println("==============================================================================\n");
        System.out.print("Género a pesquisar: ");
        String generoFilme = input.nextLine();

        System.out.println("\n==============================================================================");
        System.out.println("GRANDEECRA | FILMES DE " + generoFilme.toUpperCase());
        System.out.println("==============================================================================\n");

        File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_Filmes.csv");
        Scanner sc = new Scanner(ficheiro);

        sc.nextLine(); // Avançar o cabeçalho

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            String[] elementosLinha = linhaAtual.split(";");

            if (elementosLinha[2].equalsIgnoreCase(generoFilme)) {

                String titulo = elementosLinha[1];
                String ano = elementosLinha[4];
                String realizador = elementosLinha[3];
                String duracao = elementosLinha[5];
                String idadeMin = elementosLinha[6];
                String classific = elementosLinha[7];

                System.out.println(titulo + " (" + ano + ")");
                System.out.println("Realizador                      : " + realizador);
                System.out.println("Duração                         : " + duracao + " min");
                System.out.println("Idade mínima                    : " + idadeMin + "anos");
                System.out.println("Classificação                   : " + classific + "/10");
                System.out.println("------------------------------------------------------------------------------");
            }
        }
    }

    public static String[][] lerFicheiroMatriz(String caminho, String separador) throws FileNotFoundException {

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

        return matrizMapaSala;
    }

    public static void imprimirListaAlfabetica(int numero) {
        String[] lista = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R",
                "S", "T", "U", "V", "W", "X", "Y", "Z" };

        System.out.print(lista[numero] + "   ");
    }

    public static void imprimirMatriz(String[][] matriz) {

        int disponiveis = 0, ocupados = 0, lotacao = 0;
        double taxa;

        System.out.print("     ");

        for (int i = 0; i < matriz[0].length; i++) {
            System.out.print((i + 1) + "   ");
        }

        System.out.println();

        System.out.println("");
        for (int linha = 0; linha < matriz.length; linha++) {
            imprimirListaAlfabetica(linha);
            // System.out.print((char) ('A' + linha) + " ");

            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                if (matriz[linha][coluna].equals("1")) {
                    System.out.print(" X  ");
                    ocupados++;
                } else {
                    System.out.print(" O  ");
                    disponiveis++;
                }
            }
            System.out.println();
        }

        lotacao = disponiveis + ocupados;
        taxa = (ocupados * 100.0) / lotacao;

        System.out.println();
        System.out.println("O - Disponivel | X - Ocupado\n");
        System.out.println(
                "Lotação: " + lotacao + " | " + " Disponiveis: " + disponiveis + " | " + " Ocupados: " + ocupados);
        System.out.println("\nTaxa de ocupação: " + taxa + "%");
    }

    public static void escolherSala() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n==============================================================================");
            System.out.println("GRANDEECRA | VISUALIZAR MAPA DA SALA");
            System.out.println("==============================================================================\n");
            System.out.println("1 - SALA MAR");
            System.out.println("2 - SALA SOL");
            System.out.println("3 - SALA TERRA");
            System.out.println("0 - VOLTAR");
            System.out.println("\n===========================================\n");

            try {
                System.out.print("Escolhe uma sala: ");
                opcao = input.nextInt();

            } catch (InputMismatchException exec) {
                input.nextLine();
                opcao = -1;
            }

            switch (opcao) {
                case 1:// VER SALA MAR
                    imprimirMatriz(lerFicheiroMatriz("GrandeEcra_Ficheiros/Sala_Mar.csv", ";"));
                    break;

                case 2:// VER SALA SOL
                    imprimirMatriz(lerFicheiroMatriz("GrandeEcra_Ficheiros/Sala_Sol.csv", ";"));
                    break;

                case 3:// VER SALA TERRA
                    imprimirMatriz(lerFicheiroMatriz("GrandeEcra_Ficheiros/Sala_Terra.csv", ";"));
                    break;

                case 0:
                    // VOLTAR
                    break;

                default: // OPCAO INVALIDA
                    System.out.println("\nA opção selecionada é invalida");
                    break;
            }

        } while (opcao != 0);

    }

}
