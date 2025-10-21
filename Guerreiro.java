public class Guerreiro extends Personagem {

    // 🔸 Construtor padrão
    public Guerreiro() {
        super("Guerreiro", 120, 15, 8, 1);
    }

    // 🔸 Construtor com nome personalizado
    public Guerreiro(String nome) {
        super(nome, 120, 15, 8, 1);
    }

    // 🔸 Construtor de cópia
    public Guerreiro(Guerreiro outro) {
        super(outro);
    }

    // 🔸 Implementação do método abstrato de ataque
    @Override
    public void atacar(Personagem alvo) {
        System.out.println("\n🗡️ " + nome + " avança com sua espada contra " + alvo.getNome() + "!");
        int dado = (int)(Math.random() * 6) + 1; // rola de 1 a 6
        int dano = ataque + dado;
        System.out.println("🎲 Rolagem: " + dado + " | Dano total: " + dano);
        alvo.receberDano(dano);
    }

    // 🔸 Habilidade especial exclusiva
    public void golpePesado(Personagem alvo) {
        System.out.println("\n💥 " + nome + " usa o GOLPE PESADO!");
        int dado = (int)(Math.random() * 6) + 1;
        int dano = (ataque * 2) + dado;
        alvo.receberDano(dano);
    }
}
