package cliente;

import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import static geral.bibliotecaBasica.*;
import static cliente.funcaoEscolherSala.contarLugaresDisponiveis;

public class funcaoSalasCliente {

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

}
