public class Arqueiro extends Personagem {

    private int flechas; // número de flechas disponíveis

    // 🔸 Construtor padrão
    public Arqueiro() {
        super("Arqueiro", 100, 14, 6, 1);
        this.flechas = 10;
    }

    // 🔸 Construtor com nome personalizado
    public Arqueiro(String nome) {
        super(nome, 100, 14, 6, 1);
        this.flechas = 10;
    }

    // 🔸 Construtor de cópia
    public Arqueiro(Arqueiro outro) {
        super(outro);
        this.flechas = outro.flechas;
    }

    // 🔸 Implementação do método abstrato de ataque
    @Override
    public void atacar(Personagem alvo) {
        if (flechas <= 0) {
            System.out.println("\n🏹 " + nome + " ficou sem flechas! Usa o arco como bastão!");
            int dano = ataque / 2 + (int)(Math.random() * 4);
            alvo.receberDano(dano);
            return;
        }

        flechas--;
        System.out.println("\n🏹 " + nome + " dispara uma flecha contra " + alvo.getNome() + "!");
        int dado = (int)(Math.random() * 6) + 1;
        boolean critico = Math.random() < 0.25; // 25% de chance de crítico
        int dano = ataque + dado + (critico ? 10 : 0);

        if (critico) System.out.println("🎯 Acerto crítico!");
        System.out.println("🎲 Rolagem: " + dado + " | Dano total: " + dano + " | Flechas restantes: " + flechas);
        alvo.receberDano(dano);
    }

    // 🔸 Habilidade especial: Chuva de Flechas
    public void chuvaDeFlechas(Personagem alvo) {
        if (flechas < 3) {
            System.out.println("\n💢 " + nome + " não tem flechas suficientes para a Chuva de Flechas!");
            return;
        }

        System.out.println("\n🌧️ " + nome + " dispara uma CHUVA DE FLECHAS sobre " + alvo.getNome() + "!");
        flechas -= 3;
        int totalDano = 0;

        for (int i = 1; i <= 3; i++) {
            int dado = (int)(Math.random() * 6) + 1;
            int dano = (ataque / 2) + dado;
            totalDano += dano;
            System.out.println("Flecha " + i + ": 🎲 " + dado + " → " + dano + " de dano");
        }

        System.out.println("💥 Dano total causado: " + totalDano + " | Flechas restantes: " + flechas);
        alvo.receberDano(totalDano);
    }

    // 🔸 Recarregar flechas
    public void recarregarFlechas(int qtd) {
        flechas += qtd;
        System.out.println(nome + " recolheu " + qtd + " flechas. Total agora: " + flechas);
    }

    // 🔸 Exibir status (inclui número de flechas)
    @Override
    public void exibirStatus() {
        System.out.println("🏹 " + nome + " | Nível " + nivel);
        System.out.println("❤️ Vida: " + pontosVida + " | 🛡️ Defesa: " + defesa + " | 💥 Ataque: " + ataque + " | 🏹 Flechas: " + flechas);
        System.out.println(inventario);
    }
}
