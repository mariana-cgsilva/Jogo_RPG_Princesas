import java.util.Random;

public class Inimigo extends Personagem {

    private String tipo;
    private double chanceDeDrop; // probabilidade de soltar item

    private static final Random random = new Random();

    // 🔸 Construtor padrão
    public Inimigo() {
        super("Inimigo", 80, 10, 5, 1);
        this.tipo = "Genérico";
        this.chanceDeDrop = 0.3;
    }

    // 🔸 Construtor completo
    public Inimigo(String tipo, int pontosVida, int ataque, int defesa, int nivel, double chanceDeDrop) {
        super(tipo, pontosVida, ataque, defesa, nivel);
        this.tipo = tipo;
        this.chanceDeDrop = chanceDeDrop;
    }

    // 🔸 Construtor de cópia
    public Inimigo(Inimigo outro) {
        super(outro);
        this.tipo = outro.tipo;
        this.chanceDeDrop = outro.chanceDeDrop;
    }

    // 🔸 Implementação do método abstrato de ataque
    @Override
    public void atacar(Personagem alvo) {
        System.out.println("\n👹 " + tipo + " ataca " + alvo.getNome() + "!");
        int dado = random.nextInt(6) + 1; // rola 1–6
        int dano = ataque + dado;
        System.out.println("🎲 Rolagem: " + dado + " | Dano total: " + dano);
        alvo.receberDano(dano);
    }

    // 🔸 Método para gerar loot após ser derrotado
    public Inventario gerarLoot() {
        Inventario loot = new Inventario();

        // 30% a 60% de chance de dropar algo, conforme chanceDeDrop
        if (random.nextDouble() < chanceDeDrop) {
            int escolha = random.nextInt(3); // 0, 1 ou 2
            switch (escolha) {
                case 0:
                    loot.adicionarItem(new Item("Poção de Cura", "Restaura 30 HP", "+30 HP", 1));
                    break;
                case 1:
                    loot.adicionarItem(new Item("Flecha Mágica", "Ataque à distância", "+5 Ataque", 3));
                    break;
                case 2:
                    loot.adicionarItem(new Item("Gema de Caelum", "Brilha com energia misteriosa", "Usada em rituais", 1));
                    break;
            }
            System.out.println("💎 " + tipo + " deixou cair um item!");
        } else {
            System.out.println("⚰️ " + tipo + " não deixou nenhum item desta vez.");
        }

        return loot;
    }

    // 🔸 Exibir status do inimigo
    @Override
    public void exibirStatus() {
        System.out.println("👹 " + tipo + " | Nível " + nivel);
        System.out.println("❤️ Vida: " + pontosVida + " | 🛡️ Defesa: " + defesa + " | 💥 Ataque: " + ataque);
        System.out.println(inventario);
    }

    public String getTipo() {
        return tipo;
    }
}
