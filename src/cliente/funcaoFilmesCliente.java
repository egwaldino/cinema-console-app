package cliente;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import static geral.bibliotecaBasica.input;

public class funcaoFilmesCliente {

    /**
         * Função que permite ao cliente pesquisar filmes por gênero.
         *
         * @throws FileNotFoundException Se o ficheiro não existir, lança uma exceção
         */
        public static void pesquisarFilmes() throws FileNotFoundException {
            System.out.println("\n==============================================================================");
            System.out.println("GRANDEECRA | PESQUISAR FILMES");
            System.out.println("==============================================================================\n");
            System.out.print("Género a pesquisar: ");
            String generoFilme = input.nextLine();

            System.out.println("\n==============================================================================");
            System.out.println("GRANDEECRA | FILMES DE " + generoFilme.toUpperCase());
            System.out.println("==============================================================================\n");

            File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_Filmes.csv");
            Scanner sc = new Scanner(ficheiro);

            sc.nextLine(); // Avançar o cabeçalho

            while (sc.hasNextLine()) {
                String linhaAtual = sc.nextLine();
                String[] elementosLinha = linhaAtual.split(";");

                if (elementosLinha[2].equalsIgnoreCase(generoFilme)) {

                    String titulo = elementosLinha[1];
                    String ano = elementosLinha[4];
                    String realizador = elementosLinha[3];
                    String duracao = elementosLinha[5];
                    String idadeMin = elementosLinha[6];
                    String classific = elementosLinha[7];

                    System.out.println(titulo + " (" + ano + ")");
                    System.out.println("Realizador                      : " + realizador);
                    System.out.println("Duração                         : " + duracao + " min");
                    System.out.println("Idade mínima                    : " + idadeMin + "anos");
                    System.out.println("Classificação                   : " + classific + "/10");
                    System.out.println("------------------------------------------------------------------------------");
                }
            }

            sc.close();
        }


        public static void recomendarFilmes() throws FileNotFoundException {
            System.out.println("\n==============================================================================");
            System.out.println("GRANDEECRA | RECOMENDAR FILMES");
            System.out.println("==============================================================================\n");

            System.out.print("Idade: ");
            int idade = input.nextInt();

            input.nextLine(); // Limpar o buffer do scanner

            System.out.print("Género preferido: ");
            String generoPreferido = input.nextLine();

            System.out.print("Tempo disponível (minutos): ");
            int tempoFilme = input.nextInt();

            System.out.print("Ano mínimo de lançamento: ");
            int anoMinimo = input.nextInt();

            // Arrays para armazenar os tres melhores filmes
            String[] titulos = new String[3];
            String[] generos = new String[3];
            int[] duracoes = new int[3];
            double[] classificacoes = new double[3];
            int[] pontos = new int[3];

            int quantidadeRecomendacoes = 0;

            File ficheiro = new File("GrandeEcra_Ficheiros/GrandeEcra_Filmes.csv");
            Scanner sc = new Scanner(ficheiro);

            sc.nextLine(); // Avançar o cabeçalho

            while (sc.hasNextLine()) {
                String linhaAtual = sc.nextLine();
                String[] elementosLinha = linhaAtual.split(";");


                int idadeMinima = Integer.parseInt(elementosLinha[6]);
                String generoFilme = elementosLinha[2];
                int duracaoFilme = Integer.parseInt(elementosLinha[5]);
                int anoLancamento = Integer.parseInt(elementosLinha[4]);
                double classificacao = Double.parseDouble(elementosLinha[7]);

                // Verificar se o filme atende aos critérios do cliente
                if (idade >= idadeMinima) {

                    int pontosFilme = 0;

                    // Género preferido
                    if (generoFilme.equalsIgnoreCase(generoPreferido)) {
                        pontosFilme += 30;
                    }

                    // Duração disponível
                    if (duracaoFilme <= tempoFilme) {
                        pontosFilme += 20;
                    }

                    // Ano de lançamento
                    if (anoLancamento >= anoMinimo) {
                        pontosFilme += 10;
                    }

                    // Classificação
                    if (classificacao >= 8) {
                        pontosFilme += 20;
                    }

                    if (classificacao >= 9) {
                        pontosFilme += 10;
                    }

                    int posicao = 0;

                    // Encontrar posição pela pontuação
                    // Em caso de empate, comparar classificação
                    while (posicao < quantidadeRecomendacoes) {

                        if (pontosFilme > pontos[posicao]) {
                            break;
                        }

                        if (pontosFilme == pontos[posicao] && classificacao > classificacoes[posicao]) {
                            break;
                        }

                        posicao++;
                    }

                    if (posicao < 3) {

                        int limite = quantidadeRecomendacoes;

                        if (limite > 2) {
                            limite = 2;
                        }

                        // Deslocar os filmes existentes para abrir espaço para o novo filme
                        for (int i = limite; i > posicao; i--) {
                            if (i < 3) {
                                titulos[i] = titulos[i - 1];
                                generos[i] = generos[i - 1];
                                duracoes[i] = duracoes[i - 1];
                                classificacoes[i] = classificacoes[i - 1];
                                pontos[i] = pontos[i - 1];
                            }
                        }

                        // Inserir o novo filme na posição correta
                        titulos[posicao] = elementosLinha[1];
                        generos[posicao] = generoFilme;
                        duracoes[posicao] = duracaoFilme;
                        classificacoes[posicao] = classificacao;

                        pontos[posicao] = (int) (classificacao * 10); // Exemplo de cálculo de pontos, pode ser ajustado conforme necessário

                        if (quantidadeRecomendacoes < 3) {
                            quantidadeRecomendacoes++;
                        }
                    }
                }
            }

            sc.close();

            // Apresentar recomendações
            System.out.println("\n========== TOP 3 RECOMENDAÇÕES ==========\n");

            if (quantidadeRecomendacoes == 0) {

                System.out.println("Não foram encontrados filmes elegíveis.");

            } else {

                for (int i = 0; i < quantidadeRecomendacoes; i++) {

                    System.out.println((i + 1) + ". " + titulos[i]);
                    System.out.println("Género         : " + generos[i]);
                    System.out.println("Duração        : " + duracoes[i] + " min");
                    System.out.println("Classificação  : " + classificacoes[i] + "/10");
                    System.out.println("Pontos         : " + pontos[i]);
                    System.out.println("-----------------------------------------");
                }
            }
        }

}
