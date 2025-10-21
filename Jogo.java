import java.util.Random;
import java.util.Scanner;

public class Jogo {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static void main(String[] args) {
        System.out.println("🔥 Bem-vindo ao RPG - A Chama de Caelum 🔥");
        System.out.print("Digite o nome do seu herói: ");
        String nome = scanner.nextLine();

        Personagem jogador = escolherClasse(nome);
        System.out.println("\n✨ Que a jornada comece, " + jogador.getNome() + "! ✨\n");

        introducaoHistoria();

        // Loop principal do jogo (simples, 3 batalhas)
        for (int i = 1; i <= 3; i++) {
            System.out.println("\n==============================");
            System.out.println("🗺️  Capítulo " + i + ": Batalha " + i);
            System.out.println("==============================");
            Inimigo inimigo = gerarInimigoAleatorio(i);
            iniciarCombate(jogador, inimigo);

            if (!jogador.estaVivo()) {
                System.out.println("\n💀 Você foi derrotado... O mundo mergulha nas trevas!");
                return;
            }

            // Loot pós-batalha
            Inventario loot = inimigo.gerarLoot();
            for (Item item : loot.listarItensOrdenados()) {
                jogador.getInventario().adicionarItem(item);
            }

            System.out.println("\n🏆 Você venceu a batalha! Seu inventário agora:");
            System.out.println(jogador.getInventario());

            // Pequeno descanso
            jogador.setPontosVida(jogador.getPontosVida() + 20);
            System.out.println("⛺ Você descansa e recupera 20 de HP. HP atual: " + jogador.getPontosVida());
        }

        // Final da história
        System.out.println("\n🌅 Parabéns, " + jogador.getNome() + "!");
        System.out.println("Você recuperou a Chama de Caelum e restaurou a luz sobre Lirami!");
    }

    // 🔸 Permite escolher a classe
    private static Personagem escolherClasse(String nome) {
        System.out.println("\nEscolha sua classe:");
        System.out.println("1 - Guerreiro 🗡️");
        System.out.println("2 - Mago 🧙");
        System.out.println("3 - Arqueiro 🏹");
        System.out.print("→ ");

        int opcao;
        do {
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer
            if (opcao < 1 || opcao > 3) System.out.print("Opção inválida, escolha 1, 2 ou 3: ");
        } while (opcao < 1 || opcao > 3);

        switch (opcao) {
            case 1:
                return new Guerreiro(nome);
            case 2:
                return new Mago(nome);
            case 3:
                return new Arqueiro(nome);
            default:
                return new Guerreiro(nome); // fallback
        }
    }

    // 🔸 Introdução narrativa
    private static void introducaoHistoria() {
        System.out.println("""
            🌌 HISTÓRIA:
            A antiga cidade de Lirami vive na escuridão desde que a Chama de Caelum foi roubada.
            Dizem que criaturas corrompidas guardam o artefato nas profundezas das ruínas.
            Cabe a você enfrentá-las e restaurar a luz ao mundo.
            """);
    }

    // 🔸 Gera inimigos conforme o capítulo
    private static Inimigo gerarInimigoAleatorio(int nivel) {
        int escolha = random.nextInt(3);
        switch (escolha) {
            case 0:
                return new Inimigo("Goblin da Broca", 60 + nivel * 10, 12 + nivel * 2, 5 + nivel, nivel, 0.5);
            case 1:
                return new Inimigo("Espectro Guardião", 80 + nivel * 15, 10 + nivel * 3, 8 + nivel, nivel, 0.4);
            case 2:
                return new Inimigo("Corruptor Alado", 100 + nivel * 20, 15 + nivel * 4, 10 + nivel * 2, nivel, 0.6);
            default:
                return new Inimigo();
        }
    }

    // 🔸 Sistema de combate
    private static void iniciarCombate(Personagem jogador, Inimigo inimigo) {
        System.out.println("\n⚔️ Um " + inimigo.getTipo() + " aparece!");
        inimigo.exibirStatus();

        while (jogador.estaVivo() && inimigo.estaVivo()) {
            System.out.println("\n=== Seu turno ===");
            System.out.println("1 - Atacar");
            System.out.println("2 - Usar item");
            System.out.println("3 - Exibir status");
            System.out.println("4 - Fugir");
            System.out.print("→ ");

            int acao = scanner.nextInt();
            scanner.nextLine();

            switch (acao) {
                case 1:
                    jogador.atacar(inimigo);
                    break;
                case 2:
                    System.out.print("Digite o nome do item a usar: ");
                    String nomeItem = scanner.nextLine();
                    jogador.usarItem(nomeItem);
                    break;
                case 3:
                    jogador.exibirStatus();
                    continue;
                case 4:
                    if (random.nextDouble() < 0.4) {
                        System.out.println("💨 Você conseguiu escapar!");
                        return;
                    } else {
                        System.out.println("🚫 A fuga falhou!");
                    }
                    break;
                default:
                    System.out.println("Opção inválida!");
                    continue;
            }

            if (!inimigo.estaVivo()) {
                System.out.println("\n💀 " + inimigo.getTipo() + " foi derrotado!");
                break;
            }

            // Turno do inimigo
            System.out.println("\n=== Turno do inimigo ===");
            inimigo.atacar(jogador);
        }
    }
}
