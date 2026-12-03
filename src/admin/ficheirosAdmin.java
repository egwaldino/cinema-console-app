package admin;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static geral.bibliotecaBasica.*;

public class ficheirosAdmin {

    /**
         * Função que apresenta o submenu para consulta de ficheiros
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

}
