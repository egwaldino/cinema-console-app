package cliente;

import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

import static cliente.funcaoRegistoCliente.*;
import static cliente.funcaoFilmesCliente.*;
import static cliente.funcaoSalasCliente.*;
import static cliente.funcaoReservasCliente.*;
import static geral.bibliotecaBasica.*;


public class cliente {

    /**
     * Função que apresenta o menu do Cliente
     * @throws FileNotFoundException 
     */
    public static void menuCliente() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);
        
        int opcao;

        do {

            System.out.println("\n============= SEJA BEM VINDO/A =============\n");
            System.out.println("1 - NOVO REGISTRO");
            System.out.println("2 - CONSULTAR CARTAZ CINEMATOGRAFICO");
            System.out.println("3 - PESQUISAR FILMES");
            System.out.println("4 - VISUALIZAR MAPA DE UMA SALA");
            System.out.println("5 - RESERVAR BILHETES");
            System.out.println("6 - RECOMENDAR FILMES");
            System.out.println("7 - QUIZ CINEMATOGRAFICO");
            System.out.println("0 - VOLTAR");
            System.out.println("\n===========================================");

            try {
            System.out.print("Escolher opção: ");
            opcao = input.nextInt();

            } catch (InputMismatchException exec) {
                input.nextLine();
                opcao = -1;
            }


            switch (opcao) {
                case 1:
                    novoRegistro();
                    break;

                case 2:
                    imprimirFicheiros("GrandeEcra_Ficheiros/GrandeEcra_Cartaz.txt");
                    break;

                case 3:
                    pesquisarFilmes();
                    break;

                case 4:
                    escolherSala();
                    break;

                case 5:
                    reservarBilhetes();
                    break;

                case 6:
                    recomendarFilmes();
                    break;

                case 7:
                    //quiz()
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
