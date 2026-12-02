package cliente;

import static geral.bibliotecaBasica.imprimirListaAlfabetica;

public class funcaoEscolherSala {
    
    /**
     * Função que imprime o mapa da sala de cinema, mostrando os lugares disponíveis e ocupados.
     *
     * @param matriz A matriz que representa a sala de cinema.
     */
    public static void contarLugaresDisponiveis(String[][] matriz) {

        int disponiveis = 0, ocupados = 0, lotacao = 0;
        double taxa;

        System.out.print("     ");

        for (int i = 0; i < matriz[0].length; i++) {
            System.out.print((i + 1) + "   ");
        }

        System.out.println();

        System.out.println("");
        for (int linha = 0; linha < matriz.length; linha++) {
            imprimirListaAlfabetica(linha);
            // System.out.print((char) ('A' + linha) + " ");

            for (int coluna = 0; coluna < matriz[linha].length; coluna++) {
                if (matriz[linha][coluna].equals("1")) {
                    System.out.print(" X  ");
                    ocupados++;
                } else {
                    System.out.print(" O  ");
                    disponiveis++;
                }
            }
            System.out.println();
        }

        lotacao = disponiveis + ocupados;
        taxa = (ocupados * 100.0) / lotacao;

        System.out.println();
        System.out.println("O - Disponivel | X - Ocupado\n");
        System.out.println(
                "Lotação: " + lotacao + " | " + " Disponiveis: " + disponiveis + " | " + " Ocupados: " + ocupados);
        System.out.println("\nTaxa de ocupação: " + taxa + "%\n");
    }

}
