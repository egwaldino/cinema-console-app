package cliente;

import static geral.bibliotecaBasica.*;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class funcaoReservarBilhetes {

    /**
     * Função que permite ao cliente escolher a quantidade de bilhetes a reservar.
     * @param matriz A matriz que representa a sala de cinema.
     * @return quantidadeBilhetes A quantidade de bilhetes escolhida pelo cliente.
     * @throws FileNotFoundException Se ocorrer algum erro ao acessar o ficheiro.
     */
    public static int escolherBilhetes(String[][] matriz) throws FileNotFoundException {
        Scanner input = new Scanner(System.in);

        int quantidadeBilhetes;

        System.out.println("Quantos bilhetes deseja reservar? ");
        quantidadeBilhetes = input.nextInt();

        if (quantidadeBilhetes <= 0) {
            System.out.println("Quantidade inválida. Por favor, insira um número positivo.");
            return 0;
        }

        int disponiveis = 0;

        for (int linha = 0; linha < matriz.length; linha++) {
            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                if (matriz[linha][coluna].equals("0")) {
                    disponiveis++;
                }
            }
        }

        if (quantidadeBilhetes > disponiveis) {
            System.out.println("Quantidade de bilhetes solicitada excede o número de lugares disponíveis.");
            return 0;
        }
        return quantidadeBilhetes;
    }


    /**
     * Função que valida se o lugar escolhido está disponível.
     *
     * @param matriz A matriz que representa a sala de cinema.
     * @param linha  A linha do lugar escolhido.
     * @param coluna A coluna do lugar escolhido.
     * @return true se o lugar estiver disponível, false caso contrário.
     */
    public static boolean validarLugar(String[][] matriz, int linha, int coluna) {

        if (linha < 0 || linha >= matriz.length ||
                coluna < 0 || coluna >= matriz[linha].length) {

            System.out.println("Lugar inválido!");
            return false;
        }

        if (matriz[linha][coluna].equals("1")) {
            System.out.println("Lugar ocupado!");
            return false;
        }

        return true;
    }


    /**
     * Função que reserva os lugares na matriz e imprime a reserva efetuada.
     *
     * @param matriz            A matriz que representa a sala de cinema.
     * @param quantidadeBilhetes A quantidade de bilhetes a serem reservados.
     * @param nomeSala          O nome da sala onde a reserva está sendo feita.
     * @throws FileNotFoundException Se ocorrer algum erro ao acessar o ficheiro.
     */
    public static void reservarLugar(String[][] matriz, int quantidadeBilhetes, String nomeSala) throws FileNotFoundException {
        Scanner input = new Scanner(System.in);

        String[] filasEscolhidas = new String[quantidadeBilhetes];
        int[] lugaresEscolhidos = new int[quantidadeBilhetes];


        for (int i = 0; i < quantidadeBilhetes; i++) {
            System.out.print("Fila: ");
            String fila = input.next().toUpperCase();

            System.out.print("Lugar: ");
            int lugar = input.nextInt();


            // Converter a fila e o lugar para o índice correspondente na matriz
            int linha = obterIndiceFila(fila);
            int coluna = lugar - 1;

            if (validarLugar(matriz, linha, coluna)) {
                matriz[linha][coluna] = "1";

                filasEscolhidas[i] = fila;
                lugaresEscolhidos[i] = lugar;

                System.out.println("Lugar selecionado: " + fila + lugar);
            } else {
                System.out.println("Lugar indisponível. Por favor, escolha outro lugar.");
                i--;
            }
        }

        imprimirReserva(nomeSala, quantidadeBilhetes, filasEscolhidas, lugaresEscolhidos);
    }


    /**
     * Função que imprime a reserva efetuada pelo cliente.
     *
     * @param nomeSala          O nome da sala onde a reserva foi efetuada.
     * @param quantidadeBilhetes A quantidade de bilhetes reservados.
     * @param filasEscolhidas    Um array contendo as filas escolhidas para cada bilhete.
     * @param lugaresEscolhidos  Um array contendo os lugares escolhidos para cada bilhete.
     * @throws FileNotFoundException Se ocorrer algum erro ao acessar o ficheiro.
     */
    public static void imprimirReserva(String nomeSala, int quantidadeBilhetes, String[] filasEscolhidas, int[] lugaresEscolhidos) throws FileNotFoundException {
        System.out.println("\n***** RESERVA EFETUADA COM SUCESSO *****\n");

        System.out.print(nomeSala + " | Lugares: ");

        for (int i = 0; i < quantidadeBilhetes; i++) {

            System.out.print(filasEscolhidas[i] + lugaresEscolhidos[i] + ", ");

        }

        System.out.println(" | " + "Bilhetes reservados: " + quantidadeBilhetes);

    }
}
