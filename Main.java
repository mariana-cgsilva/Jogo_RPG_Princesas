import java.util.Random;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static void main(String[] args) {
        limparTela();
        System.out.println("==============================================");
        System.out.println("BEM-VINDO AO RPG - A CHAMA DE CAELUM");
        System.out.println("==============================================");
        System.out.println();
        System.out.println("Era uma vez o reino de Lirami — um lugar próspero, iluminado pela mística Chama de Caelum.");
        System.out.println("Mas um dia, forças sombrias surgiram do abismo e roubaram a chama, mergulhando o mundo em trevas...");
        System.out.println();
        System.out.println("Desde então, monstros e espectros vagam pelas ruínas antigas, e o desespero domina as cidades.");
        System.out.println("Os poucos guerreiros que restam perderam a esperança... até agora.");
        System.out.println();
        System.out.println("Você é o herói escolhido pelo destino para recuperar a Chama de Caelum e restaurar a luz ao mundo!");
        System.out.println("Para isso, precisará atravessar três regiões amaldiçoadas, enfrentar inimigos poderosos");
        System.out.println("e desafiar o lendário Corruptor Alado — guardião do artefato sagrado.");
        System.out.println();
        System.out.println("Cada batalha será um teste de coragem e estratégia.");
        System.out.println("Gerencie seus itens, escolha seus ataques e sobreviva à escuridão.");
        System.out.println();
        System.out.println("Seu destino começa agora...");
        System.out.println("==============================================");
        System.out.println();

        System.out.print("Digite o nome do seu herói: ");
        String nome = scanner.nextLine();

        Personagem jogador = escolherClasse(nome);

        // Kit inicial de acordo com a classe
        if (jogador instanceof Guerreiro) {
            jogador.getInventario().adicionarItem(new Item("Poção de Cura", "Restaura 30 HP", "+30 HP", 2));
            jogador.getInventario().adicionarItem(new Item("Gema de Caelum", "Item especial raro", "Brilha com energia", 1));
        } else if (jogador instanceof Mago) {
            jogador.getInventario().adicionarItem(new Item("Poção de Cura", "Restaura 30 HP", "+30 HP", 1));
            jogador.getInventario().adicionarItem(new Item("Elixir de Mana", "Restaura energia mágica", "+20 MP", 2));
        } else if (jogador instanceof Arqueiro) {
            jogador.getInventario().adicionarItem(new Item("Poção de Cura", "Restaura 30 HP", "+30 HP", 1));
            jogador.getInventario().adicionarItem(new Item("Flecha Mágica", "Ataque +5", "+5 Ataque", 5));
        }

        limparTela();
        introducaoHistoria(jogador);

        // Loop principal - 3 batalhas + chefe final
        for (int capitulo = 1; capitulo <= 3; capitulo++) {
            System.out.println("\nCapítulo " + capitulo + ": " + tituloCapitulo(capitulo));

            Inimigo inimigo = gerarInimigoAleatorio(capitulo);
            iniciarCombate(jogador, inimigo);

            if (!jogador.estaVivo()) {
                System.out.println("\n" + jogador.getNome() + " foi derrotado... As sombras tomam o mundo.");
                return;
            }

            // Loot pós-batalha
            Inventario loot = inimigo.gerarLoot();
            for (Item item : loot.listarItensOrdenados()) {
                jogador.getInventario().adicionarItem(item);
            }

            // Recuperação parcial
            jogador.setPontosVida(jogador.getPontosVida() + 20);
            System.out.println("\nVocê descansa e recupera 20 de HP. HP atual: " + jogador.getPontosVida());
        }

        // Batalha final
        System.out.println("\n==============================");
        System.out.println("CAPÍTULO FINAL - O CORRUPTOR ALADO");
        System.out.println("==============================");

        Inimigo chefe = new Inimigo("Corruptor Alado", 180, 25, 12, 5, 0.8);
        iniciarCombate(jogador, chefe);

        if (!jogador.estaVivo()) {
            System.out.println("\nO Corruptor Alado triunfou. A Chama de Caelum se apaga...");
        } else {
            finalHistoria(jogador);
        }
    }

    // =======================================================
    // GERENCIAMENTO DE INVENTÁRIO (ACESSÍVEL A QUALQUER MOMENTO)
    // =======================================================
    private static void gerenciarInventario(Personagem jogador) {
        while (true) {
            System.out.println("\n==============================");
            System.out.println("GERENCIAMENTO DE INVENTÁRIO");
            System.out.println("==============================");
            System.out.println("1 - Listar itens");
            System.out.println("2 - Adicionar item manualmente");
            System.out.println("3 - Remover item");
            System.out.println("4 - Voltar ao jogo");
            System.out.print("→ ");

            int escolha = scanner.nextInt();
            scanner.nextLine();

            switch (escolha) {
                case 1 -> {
                    System.out.println("\n" + jogador.getInventario());
                }
                case 2 -> {
                    System.out.print("Nome do item: ");
                    String nome = scanner.nextLine();
                    System.out.print("Descrição: ");
                    String descricao = scanner.nextLine();
                    System.out.print("Efeito: ");
                    String efeito = scanner.nextLine();
                    System.out.print("Quantidade: ");
                    int qtd = scanner.nextInt();
                    scanner.nextLine();

                    jogador.getInventario().adicionarItem(new Item(nome, descricao, efeito, qtd));
                    System.out.println("Item adicionado com sucesso!");
                }
                case 3 -> {
                    System.out.print("Nome do item a remover: ");
                    String nome = scanner.nextLine();
                    System.out.print("Quantidade a remover: ");
                    int qtd = scanner.nextInt();
                    scanner.nextLine();

                    boolean removido = jogador.getInventario().removerItem(nome, qtd);
                    if (removido)
                        System.out.println("Item removido com sucesso!");
                    else
                        System.out.println("Item não encontrado ou quantidade insuficiente.");
                }
                case 4 -> {
                    System.out.println("Voltando ao jogo...");
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    // =======================================================
    // MÉTODOS DO JOGO
    // =======================================================

    private static Personagem escolherClasse(String nome) {
        System.out.println("\nEscolha sua classe:");
        System.out.println("1 - Guerreiro (Alta vida e defesa)");
        System.out.println("2 - Mago (Ataques poderosos, usa mana)");
        System.out.println("3 - Arqueiro (Críticos e ataques à distância)");
        System.out.print("→ ");

        int opcao;
        do {
            opcao = scanner.nextInt();
            scanner.nextLine();
        } while (opcao < 1 || opcao > 3);

        return switch (opcao) {
            case 1 -> new Guerreiro(nome);
            case 2 -> new Mago(nome);
            case 3 -> new Arqueiro(nome);
            default -> new Guerreiro(nome);
        };
    }

    private static void introducaoHistoria(Personagem jogador) {
        System.out.println("A antiga cidade de Lirami vive nas sombras desde que a lendária Chama de Caelum foi roubada.");
        System.out.println("Criaturas corrompidas dominam as ruínas, e apenas um herói poderá restaurar a luz ao mundo.");
        System.out.println("Herói escolhido: " + jogador.getNome());
        System.out.println("\nPressione ENTER para começar sua jornada...");
        scanner.nextLine();
    }

    private static Inimigo gerarInimigoAleatorio(int capitulo) {
        int escolha = random.nextInt(3);
        return switch (escolha) {
            case 0 -> new Inimigo("Goblin da Broca", 70 + capitulo * 15, 12 + capitulo * 3, 5 + capitulo, capitulo, 0.5);
            case 1 -> new Inimigo("Espectro Guardião", 80 + capitulo * 20, 14 + capitulo * 3, 7 + capitulo, capitulo, 0.4);
            case 2 -> new Inimigo("Serpente das Brumas", 100 + capitulo * 25, 16 + capitulo * 4, 9 + capitulo, capitulo, 0.6);
            default -> new Inimigo();
        };
    }

    private static void iniciarCombate(Personagem jogador, Inimigo inimigo) {
        limparTela();
        System.out.println("Um " + inimigo.getTipo() + " aparece!");
        inimigo.exibirStatus();

        while (jogador.estaVivo() && inimigo.estaVivo()) {
            System.out.println("\n=== Seu turno ===");
            System.out.println("1 - Atacar");
            System.out.println("2 - Usar item");
            System.out.println("3 - Exibir status");
            System.out.println("4 - Fugir");
            System.out.println("5 - Gerenciar inventário");
            System.out.print("→ ");

            int acao = scanner.nextInt();
            scanner.nextLine();

            switch (acao) {
                case 1 -> jogador.atacar(inimigo);
                case 2 -> {
                    System.out.println("\nSeus itens:");
                    System.out.println(jogador.getInventario());
                    System.out.print("Digite o nome do item a usar: ");
                    String nomeItem = scanner.nextLine();
                    jogador.usarItem(nomeItem);
                }
                case 3 -> jogador.exibirStatus();
                case 4 -> {
                    if (random.nextDouble() < 0.4) {
                        System.out.println("Você conseguiu escapar!");
                        return;
                    } else {
                        System.out.println("A fuga falhou!");
                    }
                }
                case 5 -> gerenciarInventario(jogador);
                default -> System.out.println("Opção inválida!");
            }

            if (!inimigo.estaVivo()) {
                System.out.println("\n" + inimigo.getTipo() + " foi derrotado!");
                break;
            }

            System.out.println("\n=== Turno do inimigo ===");
            inimigo.atacar(jogador);
        }
    }

    private static String tituloCapitulo(int cap) {
        return switch (cap) {
            case 1 -> "As Sombras de Lirami";
            case 2 -> "As Ruínas de Caelum";
            case 3 -> "O Santuário Corrompido";
            default -> "Desconhecido";
        };
    }

    private static void finalHistoria(Personagem jogador) {
        System.out.println("Você derrotou o Corruptor Alado!");
        System.out.println("A Chama de Caelum brilha novamente sobre as terras de Lirami.");
        System.out.println("As trevas se dissipam e a esperança renasce.");
        System.out.println("Parabéns, " + jogador.getNome() + "!");
        System.out.println("Sua jornada se tornou uma lenda entre os povos da Luz.");
    }

    private static void limparTela() {
        for (int i = 0; i < 10; i++) System.out.println();
    }
}
