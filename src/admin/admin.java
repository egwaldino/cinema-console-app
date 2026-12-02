package admin;

import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

import static admin.ficheirosAdmin.*;
import static admin.funcaoVisualizarSala.*;
import static admin.funcoesTopFilmes.*;
import static admin.funcaoEstatisticas.*;


public class admin {

    /**
     * Função que apresenta o menu do Administrador
     */
    public static void menuAdmin() throws FileNotFoundException {
        Scanner input = new Scanner(System.in);

        int opcao;

        do {

            System.out.println("============= SEJA BEM VINDO/A DE VOLTA =============\n");
            System.out.println("1 - CONSULTAR FICHEIROS");
            System.out.println("2 - ESTATÍSTICAS GERAIS DE VENDAS");
            System.out.println("3 - RECEITA POR SALA");
            System.out.println("4 - RECEITA POR FILME");
            System.out.println("5 - TOP 3 FILMES COM MAIOR RECEITA");
            System.out.println("6 - RESETAR LOTAÇÃO DE UMA SALA");
            System.out.println("0 - VOLTAR");
            System.out.println("\n===================================================");

            try {
                System.out.print("Escolher opção: ");
                opcao = input.nextInt();
            } catch (InputMismatchException exc) {
                opcao = -1;
                input.nextLine();
            }

            switch (opcao) {
                case 1:
                    submenuConsultarFicheiros();
                    break;

                case 2:
                    imprimirEstatisticas();
                    break;

                case 3:
                    receitaSala();
                    break;

                case 4:
                    receitaFilme();
                    break;

                case 5:
                    topFilmes();
                    break;

                case 6:
                    resetarSala();
                    break;

                case 0:
                    // VOLTAR
                    break;

                case -1:
                    // ERRO DE INPUT
                    System.out.println("Deixa de ser nabo, só aceita números!");
                    break;

                default: // OPCAO INVALIDA
                    System.out.println("\nA opção selecionada é invalida");
                    break;
            }

        } while (opcao != 0);

        input.close();
    }
}
