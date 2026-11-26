package admin;

import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

import static admin.admin.menuAdmin;

public class bibliotecaAdmin {


    /**
     * Função que apresenta o submenu de consulta de ficheiros
     *
     * @throws FileNotFoundException
     */
    public static void submenuConsultarFicheiros() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n============= CONSULTAR FICHEIROS =============\n");
            System.out.println("1 - FICHEIRO DE LOGIN DO ADMIN");
            System.out.println("2 - FICHEIRO DOS BILHETES");
            System.out.println("3 - FICHEIRO DO CARTAZ");
            System.out.println("4 - FICHEIRO DO COPYRIGHT");
            System.out.println("5 - FICHEIRO DOS FILMES");
            System.out.println("6 - FICHEIRO DO QUIZ");
            System.out.println("7 - FICHEIRO SALA MAR");
            System.out.println("8 - FICHEIRO SALA SOL");
            System.out.println("9 - FICHEIRO SALA TERRA");
            System.out.println("0 - VOLTAR");
            System.out.println("\n===================================================");

            System.out.print("Escolher Ficheiro: ");
            opcao = input.nextInt();


            switch (opcao) {
                case 1: // FICHEIRO DE LOGIN DO ADMIN
                    System.out.println("================== CREDENCIAIS DO ADMIN ==================\n");
                    consultarFicheiros("GrandeEcra_Ficheiros/GrandeEcra_AdminLogin.csv");
                    break;

                case 2: // FICHEIRO DOS BILHETES
                    System.out.println("================== BILHETES ==================\n");
                    consultarFicheiros("GrandeEcra_Ficheiros/GrandeEcra_Bilhetes.csv");
                    break;

                case 3: // FICHEIRO DO CARTAZ
                    System.out.println("================== CARTAZ ==================\n");
                    consultarFicheiros("GrandeEcra_Ficheiros/GrandeEcra_Cartaz.csv");
                    break;

                case 4: // FICHEIRO DO COPYRIGHT
                    System.out.println("================== CREDENCIAIS DO ADMIN ==================\n");
                    consultarFicheiros("GrandeEcra_Ficheiros/GrandeEcra_Copyright.csv");
                    break;

                case 5: // FICHEIRO DOS FILMES
                    System.out.println("================== FILMES ==================\n");
                    consultarFicheiros("GrandeEcra_Ficheiros/GrandeEcra_Filmes.csv");
                    break;

                case 6: // FICHEIRO DO QUIZ
                    System.out.println("================== QUIZ CINEMATOGRAFICO ==================\n");
                    consultarFicheiros("GrandeEcra_Ficheiros/GrandeEcra_Quiz.csv");
                    break;

                case 7: // FICHEIRO SALA MAR
                    System.out.println("================== SALA MAR ==================\n");
                    consultarFicheiros("GrandeEcra_Ficheiros/Sala_Mar.csv");
                    break;

                case 8: // FICHEIRO SALA SOL
                    System.out.println("================== SALA SOL ==================\n");
                    consultarFicheiros("GrandeEcra_Ficheiros/Sala_Sol.csv");
                    break;

                case 9: // FICHEIRO SALA TERRA
                    System.out.println("================== SALA TERRA ==================\n");
                    consultarFicheiros("GrandeEcra_Ficheiros/Sala_Terra.csv");
                    break;

                case 0:
                    // VOLTAR
                    break;

                default: // OPCAO INVALIDA
                    System.out.println("\nO ficheiro selecionado não existe");
                    break;
            }

        } while (opcao != 0);
    }


    /**
     * Funcção destinada para a consulta de ficheiros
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
    }


    /**
     * Função que conta o numero de linhas de um ficheiro
     * @param caminho
     * @return contadoeLinhas
     * @throws FileNotFoundException
     */
    public static int contarNumeroDeLinhas(String caminho) throws FileNotFoundException {
        File ficheiro = new File(caminho);
        Scanner sc = new Scanner(ficheiro);

        int contadorLinhas = 0;

        while (sc.hasNextLine()) {
            contadorLinhas++;
            sc.nextLine();
        }
        return contadorLinhas;
    }


    /**
     * Função que trata da autenticação do administrador
     * @return true se for a condição for verdadeira e false se a condição for falsa
     * @param username
     * @param password
     * @throws FileNotFoundException
     */
    public static boolean auth(String username, String password) throws FileNotFoundException {
        File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_AdminLogin.csv");
        Scanner sc = new Scanner(ficheiro);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            String[] linhaSeparada = linha.split(";");

            if (linhaSeparada[0].equals(username) && linhaSeparada[1].equals(password)) {
                menuAdmin();
                return true;
            }
        }
        System.out.println("Credenciais Inválidas");
        return false;
    }


    /**
     * Função para imprimir a estatistica geral de vendas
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

            bilhetesVendidos = contarNumeroDeLinhas("GrandeEcra_Ficheiros/GrandeEcra_Bilhetes.csv") -1;
            receitaTotal += Double.parseDouble(elementosLinha[10]);
            mediaBilhete = (receitaTotal / (contarNumeroDeLinhas("GrandeEcra_Ficheiros/GrandeEcra_Bilhetes.csv") -1));

        }

        System.out.println("Total de bilhetes vendidos: " + bilhetesVendidos);
        System.out.println("Receita total: " + receitaTotal + " EUR");
        System.out.println("Valor medio por bilhete: " + mediaBilhete);
    }
}
