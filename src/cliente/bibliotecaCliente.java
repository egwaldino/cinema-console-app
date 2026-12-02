package cliente;

import static geral.bibliotecaBasica.*;
import static cliente.funcaoReservarBilhetes.*;
import static cliente.funcaoEscolherSala.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class bibliotecaCliente {

    /**
     * Função que regista um novo cliente, solicitando informações como nome, telefone e email. As informações são exibidas na tela após o registro.
     * 
     * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
     */
    public static void novoRegistro() {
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


    /**
     * Função que permite ao cliente pesquisar filmes por gênero.
     *
     * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
     */
    public static void pesquisarFilmes() throws FileNotFoundException {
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

        sc.close();
    }

    
    /**
     * Função que permite ao cliente escolher a sala de cinema.
     *
     * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
     */
    public static void escolherSala() throws FileNotFoundException {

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
                    contarLugaresDisponiveis(lerMatrizFicheiro("GrandeEcra_Ficheiros/Sala_Mar.csv", ";"));
                    break;

                case 2:// VER SALA SOL
                    contarLugaresDisponiveis(lerMatrizFicheiro("GrandeEcra_Ficheiros/Sala_Sol.csv", ";"));
                    break;

                case 3:// VER SALA TERRA
                    contarLugaresDisponiveis(lerMatrizFicheiro("GrandeEcra_Ficheiros/Sala_Terra.csv", ";"));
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

    /**
     * Função para reservar bilhetes em uma sala específica, atualizando o ficheiro correspondente.
     *
     * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
     */
    public static void reservarBilhetes() throws FileNotFoundException {
        int opcao;

        do {
            System.out.println("\n==============================================================================");
            System.out.println("GRANDEECRA | RESERVAR BILHETES");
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
                case 1:// SALA MAR
                    validarQuantidadeBilhetes("GrandeEcra_Ficheiros/Sala_Mar_Copy.csv", ";", "SALA MAR");

                    break;

                case 2:// SALA SOL
                    validarQuantidadeBilhetes("GrandeEcra_Ficheiros/Sala_Sol_Copy.csv", ";", "SALA SOL");
                    break;

                case 3:// SALA TERRA
                    validarQuantidadeBilhetes("GrandeEcra_Ficheiros/Sala_Terra_Copy.csv", ";", "SALA TERRA");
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

    /**
     * Função que valida a quantidade de bilhetes a reservar, verifica se os lugares estão disponíveis e atualiza o ficheiro
     * @param caminhoFicheiro    Caminho para o ficheiro da sala
     * @param separador          Separador utilizado no ficheiro
     * @param nomeSala           Nome da sala
     * @throws FileNotFoundException Se o ficheiro não for encontrado
     */
    public static void validarQuantidadeBilhetes(String caminhoFicheiro, String separador, String nomeSala) throws FileNotFoundException {

        // Ler a matriz do ficheiro
        String[][] matriz = lerMatrizFicheiro(caminhoFicheiro, separador);

        // Obter a quantidade de bilhetes
        int quantidadeBilhetes = escolherBilhetes(matriz);

        if (quantidadeBilhetes <= 0) {
            return;
        }

        // Reservar os lugares na matriz
        reservarLugar(matriz, quantidadeBilhetes, nomeSala);

        // Atualizar o ficheiro de volta
        escreverMatrizFicheiro(caminhoFicheiro, matriz, separador);
    }

}
