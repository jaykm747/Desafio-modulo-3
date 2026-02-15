import java.util.Scanner;
import java.util.Random;

    public class Main {

        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            int[] limiteMaximo = {50, 100, 200};
            int[] tentativasMaximas = {10, 7, 5};
            int[] pontuacaoBase = {100, 200, 300};
            String[] nomesNiveis = {"Fácil", "Médio", "Difícil"};

            int[] historicoPontuacao = new int[10];
            String[] historicoNivel = new String[10];
            int indiceHistorico = 0;

            boolean jogoAtivo = true;

            while (jogoAtivo) {

                System.out.println("\n INÍCIO");
                System.out.println("1 - Iniciar Novo Jogo");
                System.out.println("2 - Regras");
                System.out.println("3 - Histórico");
                System.out.println("4 - Sair do jogo");

                int opcao = scanner.nextInt();

                switch (opcao) {

                    case 1:

                        System.out.println("Escolha o nível:");
                        System.out.println("1 - Fácil");
                        System.out.println("2 - Médio");
                        System.out.println("3 - Difícil");

                        int nivel = scanner.nextInt() - 1;

                        int limite = limiteMaximo[nivel];
                        int maxTentativas = tentativasMaximas[nivel];
                        int base = pontuacaoBase[nivel];

                        int numeroSecreto = random.nextInt(limite) + 1;
                        int tentativasUsadas = 0;
                        boolean acertou = false;

                        for (int i = 1; i <= maxTentativas; i++) {

                            System.out.println("Tentativa " + i + " de " + maxTentativas);
                            System.out.println("Digite um número entre 1 e " + limite + ":");
                            int palpite = scanner.nextInt();

                            tentativasUsadas++;

                            if (palpite == numeroSecreto) {
                                System.out.println("Acertou!Parabéns");
                                acertou = true;
                                break;

                            } else if (palpite > numeroSecreto) {
                                System.out.println("MENOR!");
                            } else {
                                System.out.println("MAIOR!");
                            }
                        }

                        int pontuacao = 0;

                        if (acertou) {
                            int tentativasRestantes = maxTentativas - tentativasUsadas;
                            pontuacao = base - (tentativasUsadas * 10);
                            pontuacao += tentativasRestantes * 50;

                            System.out.println("Sua pontuação foi: " + pontuacao);
                        } else {
                            System.out.println("Você perdeu! O número era: " + numeroSecreto);
                        }

                        historicoPontuacao[indiceHistorico] = pontuacao;
                        historicoNivel[indiceHistorico] = nomesNiveis[nivel];

                        indiceHistorico++;
                        if (indiceHistorico == 10) {
                            indiceHistorico = 0;
                        }

                        break;

                    case 2:
                        System.out.println("\n REGRAS");
                        System.out.println("Escolha um nível e tente adivinhar o número");
                        System.out.println("Em cada erro você perde pontos");
                        System.out.println("Cada tentativa não usada dá bônus de 50 pontos");
                        break;

                    case 3:
                        System.out.println("\n SEU HISTÓRICO");
                        for (int i = 0; i < 10; i++) {
                            if (historicoPontuacao[i] != 0) {
                                System.out.println("Nível: " + historicoNivel[i] +
                                        " | Pontuação: " + historicoPontuacao[i]);
                            }
                        }
                        break;

                    case 4:
                        jogoAtivo = false;
                        System.out.println("Estamos encerrando seu jogo");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }
            }

            scanner.close();
        }
    }
