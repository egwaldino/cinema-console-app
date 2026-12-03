import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

import static admin.funcaoAutenticacao.auth;
import static cliente.cliente.menuCliente;
import static geral.bibliotecaBasica.*;

/**
 * Função principal que inicia o programa no console
 */
public class menuInicial {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(System.in);
        
        int opcao;

        do {

            System.out.println("============= GRANDEECRA =============");
            System.out.println("Grandes histórias merecem um grande ecrã\n");
            System.out.println("1 - ADMIN");
            System.out.println("2 - CLIENTE");
            System.out.println("0 - SAIR");
            System.out.println("\n=====================================");

            try {
                System.out.print("Escolher opção: ");
                opcao = input.nextInt();

            } catch (InputMismatchException e) {
                input.nextLine(); //Limpar o buffer
                opcao = -1;
            }

            switch (opcao) {
                case 1: // ADMIN
                    System.out.println("Nome de usuário: ");
                    String usernameInput = input.next();

                    System.out.println("Palavra passe: ");
                    String passwordInput = input.next();

                    auth(usernameInput, passwordInput);
                    break;

                case 2: // CLIENTE
                    menuCliente();
                    break;

                case 0: // SAIR
                    copywrite("GrandeEcra_Ficheiros/GrandeEcra_Copyright.txt");
                    break;


                default: // OPCAO INVALIDA
                    System.out.println("\nA opção selecionada é invalida");
                    break;
            }

        }
        while (opcao != 0);

    }
}
