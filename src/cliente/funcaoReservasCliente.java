package cliente;

import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import static geral.bibliotecaBasica.*;
import static cliente.funcaoReservarBilhetes.*;

public class funcaoReservasCliente {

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
                        validarQuantidadeBilhetes("GrandeEcra_Ficheiros/Sala_Mar.csv", ";", "SALA MAR");

                        break;

                    case 2:// SALA SOL
                        validarQuantidadeBilhetes("GrandeEcra_Ficheiros/Sala_Sol.csv", ";", "SALA SOL");
                        break;

                    case 3:// SALA TERRA
                        validarQuantidadeBilhetes("GrandeEcra_Ficheiros/Sala_Terra.csv", ";", "SALA TERRA");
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
