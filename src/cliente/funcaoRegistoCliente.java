package cliente;

import static geral.bibliotecaBasica.*;

public class funcaoRegistoCliente {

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

}
