package admin;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static geral.bibliotecaBasica.*;

public class funcaoVisualizarSala {

    /**
         * Função que permite resetar a lotação de uma sala específica
         * @param caminhoFicheiro Caminho para o ficheiro da sala
         * @param nomeSala Nome da sala
         * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
         */
        public static void resetarSala() throws FileNotFoundException {
            Scanner input = new Scanner(System.in);
            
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
                        resetarLotacaoSala("GrandeEcra_Ficheiros/Sala_Mar.csv", "Sala Mar");
                        break;
                    case 2:
                        // Lógica para resetar a lotação da Sala Sol
                        resetarLotacaoSala("GrandeEcra_Ficheiros/Sala_Sol.csv", "Sala Sol");
                        break;
                    case 3:
                        // Lógica para resetar a lotação da Sala Terra
                        resetarLotacaoSala("GrandeEcra_Ficheiros/Sala_Terra.csv", "Sala Terra");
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
