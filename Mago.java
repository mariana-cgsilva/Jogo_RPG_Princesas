public class Mago extends Personagem {

    private int mana; // recurso extra para magias

    // 🔸 Construtor padrão
    public Mago() {
        super("Mago", 90, 18, 4, 1);
        this.mana = 50;
    }

    // 🔸 Construtor com nome personalizado
    public Mago(String nome) {
        super(nome, 90, 18, 4, 1);
        this.mana = 50;
    }

    // 🔸 Construtor de cópia
    public Mago(Mago outro) {
        super(outro);
        this.mana = outro.mana;
    }

    // 🔸 Implementação do método abstrato de ataque
    @Override
    public void atacar(Personagem alvo) {
        if (mana < 10) {
            System.out.println("\n✨ " + nome + " está sem mana suficiente! Realiza um ataque fraco com o cajado.");
            int dano = ataque / 2 + (int)(Math.random() * 4);
            alvo.receberDano(dano);
            return;
        }

        System.out.println("\n🔥 " + nome + " lança uma bola de fogo contra " + alvo.getNome() + "!");
        int dado = (int)(Math.random() * 8) + 1; // 1 a 8
        int dano = ataque + dado + 5; // bônus mágico
        mana -= 10;
        System.out.println("🎲 Rolagem: " + dado + " | Dano total: " + dano + " | Mana restante: " + mana);
        alvo.receberDano(dano);
    }

    // 🔸 Habilidade especial: Tempestade Arcana
    public void tempestadeArcana(Personagem alvo) {
        if (mana < 20) {
            System.out.println("\n⚡ " + nome + " não tem mana suficiente para usar Tempestade Arcana!");
            return;
        }

        System.out.println("\n⚡ " + nome + " conjura a TEMPESTADE ARCANA sobre " + alvo.getNome() + "!");
        int dado = (int)(Math.random() * 10) + 1; // 1 a 10
        int dano = (ataque * 2) + dado + 10;
        mana -= 20;
        System.out.println("🎲 Rolagem: " + dado + " | Dano total: " + dano + " | Mana restante: " + mana);
        alvo.receberDano(dano);
    }

    // 🔸 Regenerar mana
    public void regenerarMana(int quantidade) {
        mana += quantidade;
        System.out.println(nome + " regenerou " + quantidade + " de mana. Total: " + mana);
    }

    // 🔸 Exibir status (sobrescreve para incluir mana)
    @Override
    public void exibirStatus() {
        System.out.println("🧙 " + nome + " | Nível " + nivel);
        System.out.println("❤️ Vida: " + pontosVida + " | 🛡️ Defesa: " + defesa + " | 💥 Ataque: " + ataque + " | 🔮 Mana: " + mana);
        System.out.println(inventario);
    }
}
