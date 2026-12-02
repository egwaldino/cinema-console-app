package admin;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static admin.admin.menuAdmin;

public class funcaoAutenticacao {

    /**
     * Função que permite autenticar o admin
     *
     * @param username Nome de utilizador do admin
     * @param password Palavra-passe do admin
     * @return true se as credenciais forem válidas, false caso contrário
     * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
     */
    public static boolean auth(String username, String password) throws FileNotFoundException {
        File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_AdminLogin.csv");
        Scanner sc = new Scanner(ficheiro);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            String[] linhaSeparada = linha.split(";");

            if (linhaSeparada[0].equals(username) && linhaSeparada[1].equals(password)) {
                menuAdmin();
                return true;
            }
        }
        System.out.println("Credenciais Inválidas");

        sc.close();
        return false;
    }

}
