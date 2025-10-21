public abstract class Personagem {
    protected String nome;
    protected int pontosVida;
    protected int ataque;
    protected int defesa;
    protected int nivel;
    protected Inventario inventario;

    // 🔸 Construtor padrão
    public Personagem() {
        this.inventario = new Inventario();
    }

    // 🔸 Construtor completo
    public Personagem(String nome, int pontosVida, int ataque, int defesa, int nivel) {
        this.nome = nome;
        this.pontosVida = pontosVida;
        this.ataque = ataque;
        this.defesa = defesa;
        this.nivel = nivel;
        this.inventario = new Inventario();
    }

    // 🔸 Construtor de cópia
    public Personagem(Personagem outro) {
        this.nome = outro.nome;
        this.pontosVida = outro.pontosVida;
        this.ataque = outro.ataque;
        this.defesa = outro.defesa;
        this.nivel = outro.nivel;
        this.inventario = outro.inventario.clone();
    }

    // 🔸 Métodos getters e setters
    public String getNome() {
        return nome;
    }

    public int getPontosVida() {
        return pontosVida;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefesa() {
        return defesa;
    }

    public int getNivel() {
        return nivel;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setPontosVida(int pontosVida) {
        this.pontosVida = pontosVida;
    }

    // 🔸 Método abstrato — será implementado nas subclasses
    public abstract void atacar(Personagem alvo);

    // 🔸 Método para receber dano
    public void receberDano(int dano) {
        int danoFinal = Math.max(1, dano - defesa); // garante no mínimo 1 de dano
        pontosVida -= danoFinal;
        if (pontosVida < 0) pontosVida = 0;
        System.out.println(nome + " recebeu " + danoFinal + " de dano. HP restante: " + pontosVida);
    }

    // 🔸 Verifica se ainda está vivo
    public boolean estaVivo() {
        return pontosVida > 0;
    }

    // 🔸 Usa item do inventário
    public void usarItem(String nomeItem) {
        Item item = inventario.buscarItem(nomeItem);
        if (item == null) {
            System.out.println(nome + " não possui o item " + nomeItem + ".");
            return;
        }

        switch (nomeItem.toLowerCase()) {
            case "poção de cura":
                pontosVida += 30;
                inventario.removerItem(nomeItem, 1);
                System.out.println(nome + " usou Poção de Cura! +30 HP (HP atual: " + pontosVida + ")");
                break;

            case "elixir de mana":
                // efeito opcional se usar mana
                inventario.removerItem(nomeItem, 1);
                System.out.println(nome + " usou Elixir de Mana!");
                break;

            default:
                System.out.println("O item " + nomeItem + " não tem efeito definido ainda.");
                break;
        }
    }

    // 🔸 Exibe status do personagem
    public void exibirStatus() {
        System.out.println("⚔️ " + nome + " | Nível " + nivel);
        System.out.println("❤️ Vida: " + pontosVida + " | 🛡️ Defesa: " + defesa + " | 💥 Ataque: " + ataque);
        System.out.println(inventario);
    }

    @Override
    public String toString() {
        return nome + " (Nv " + nivel + ") - HP: " + pontosVida + " | ATK: " + ataque + " | DEF: " + defesa;
    }
}
