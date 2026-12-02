package admin;

import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

import static admin.admin.menuAdmin;
import static geral.bibliotecaBasica.*;

public class bibliotecaAdmin {

    /**
     * Função que apresenta o submenu para consulta de ficheiros
     *
     * @throws FileNotFoundException
     */
    public static void submenuConsultarFicheiros() throws FileNotFoundException {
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

    /**
     * Função que permite autenticar o admin
     *
     * @param username Nome de utilizador do admin
     * @param password Palavra-passe do admin
     * @return true se as credenciais forem válidas, false caso contrário
     * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
     */
    public static boolean auth(String username, String password) throws FileNotFoundException {
        File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_AdminLogin.csv");
        @SuppressWarnings("resource")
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
        sc.close();
        return false;
    }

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

    /**
     * Função que permite consultar os 3 filmes com maior receita
     *
     * @throws FileNotFoundException
     */
    public static void maiorReceita() throws FileNotFoundException {

        //int contador = 0;
        int bilhetesVendidos = 0;

        double receitaTotal_1 = 0;
        double receitaTotal_2 = 0;
        //double receitaTotal_3 = 0;

        File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_Bilhetes.csv");
        Scanner sc = new Scanner(ficheiro);

        sc.nextLine(); // Avançar o cabeçalho

        String[] nomeFilmeGuardado = new String[100];

        while (sc.hasNextLine()) {
            String linhaAtual = sc.nextLine();
            String[] elementosLinha = linhaAtual.split(";");
            //String nomeFilme = elementosLinha[5];

            if (elementosLinha[5].equals(nomeFilmeGuardado)) {
                receitaTotal_1 += Double.parseDouble(elementosLinha[10]);
                bilhetesVendidos++;
                //contador++;
            }

        }

        System.out.println("==============================================================================\n");
        System.out.println("GRANDEECRA | TOP 3 FILMES COM MAIOR RECEITA\n");
        System.out.println("==============================================================================\n");
        System.out.println("Sala                 Bilhetes              Receitas (EUR)");
        System.out.println("------------------------------------------------------------------------------");
        System.out.println("Filme                    : ");
        System.out.println("Bilhetes vendido         : " + bilhetesVendidos);
        System.out.println("Receita total            : " + receitaTotal_1);
        System.out.println("Receita total2            : " + receitaTotal_2);
        System.out.println("------------------------------------------------------------------------------");

        sc.close();
    }

    /**
     * Função que permite resetar a lotação de uma sala específica
     * @param caminhoFicheiro Caminho para o ficheiro da sala
     * @param nomeSala Nome da sala
     * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
     */
    public static void resetarSala() throws FileNotFoundException {
        System.out.println("==============================================================================\n");
        System.out.println("GRANDEECRA | RESETAR LOTAÇÃO DE UMA SALA\n");
        System.out.println("==============================================================================\n");
        System.out.println("Escolha a sala que deseja resetar a lotação:\n");
        System.out.println("1 - SALA MAR");
        System.out.println("2 - SALA SOL");
        System.out.println("3 - SALA TERRA");
        System.out.println("0 - VOLTAR");
        System.out.println("\n===========================================\n");
        int numeroSala = input.nextInt();

        System.out.print("Confirma a reposição da lotação (S/N): ");
        String confirmacao = input.next();

        if (confirmacao.equalsIgnoreCase("S")) {
            switch (numeroSala) {
                case 1:
                    // Lógica para resetar a lotação da Sala Mar
                    resetarLotacaoSala("GrandeEcra_Ficheiros/Sala_Mar_Copy.csv", "Sala Mar");
                    break;
                case 2:
                    // Lógica para resetar a lotação da Sala Sol
                    resetarLotacaoSala("GrandeEcra_Ficheiros/Sala_Sol_Copy.csv", "Sala Sol");
                    break;
                case 3:
                    // Lógica para resetar a lotação da Sala Terra
                    resetarLotacaoSala("GrandeEcra_Ficheiros/Sala_Terra_Copy.csv", "Sala Terra");
                    break;
                case 0:
                    // VOLTAR
                    break;
                default:
                    System.out.println("Opção inválida. Por favor, escolha uma opção válida.");
                    break;
            }
        } else if (confirmacao.equalsIgnoreCase("N")) {
            System.out.println("Operação cancelada. A lotação da sala não foi alterada.");
        }
    }

    /**
     * Função que reseta a lotação de uma sala específica
     *
     * @param caminhoFicheiro Caminho para o ficheiro da sala
     * @param nomeSala        Nome da sala a ser resetada
     * @throws FileNotFoundException
     */
    public static void resetarLotacaoSala(String caminhoFicheiro, String nomeSala) throws FileNotFoundException {
        String[][] matriz = lerMatrizFicheiro(caminhoFicheiro, ";");
        int ocupados = 0, disponiveis = 0;

        // Contar os lugares ocupados antes do reset.
        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                if (matriz[linha][coluna].equals("1")) {
                    matriz[linha][coluna] = "0";
                    ocupados++;
                }
            }
        }

        // Escrever a matriz atualizada de volta para o ficheiro
        escreverMatrizFicheiro(caminhoFicheiro, matriz, ";");

        // Contar os lugares disponíveis depois do reset.
        disponiveis = matriz.length * matriz[0].length;

        System.out.println(ocupados + " lugares libertados.");
        System.out.println(nomeSala + ": " + disponiveis + " lugares disponíveis de " + disponiveis);
    }

}
