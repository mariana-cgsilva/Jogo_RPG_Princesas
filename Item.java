public class Item implements Comparable<Item>, Cloneable {
    private String nome;
    private String descricao;
    private String efeito;
    private int quantidade;

    // 🔸 Construtor padrão
    public Item() {
    }

    // 🔸 Construtor com parâmetros
    public Item(String nome, String descricao, String efeito, int quantidade) {
        this.nome = nome;
        this.descricao = descricao;
        this.efeito = efeito;
        this.quantidade = quantidade;
    }

    // 🔸 Construtor de cópia
    public Item(Item outro) {
        this.nome = outro.nome;
        this.descricao = outro.descricao;
        this.efeito = outro.efeito;
        this.quantidade = outro.quantidade;
    }

    // 🔸 Métodos getters e setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getEfeito() {
        return efeito;
    }

    public void setEfeito(String efeito) {
        this.efeito = efeito;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    // 🔸 Aumenta quantidade se for o mesmo item
    public void adicionarQuantidade(int qtd) {
        this.quantidade += qtd;
    }

    // 🔸 Implementação de equals e hashCode (baseado no nome)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Item)) return false;
        Item outro = (Item) obj;
        return this.nome.equalsIgnoreCase(outro.nome);
    }

    @Override
    public int hashCode() {
        return this.nome.toLowerCase().hashCode();
    }

    // 🔸 Implementação de compareTo (ordenação alfabética)
    @Override
    public int compareTo(Item outro) {
        return this.nome.compareToIgnoreCase(outro.nome);
    }

    // 🔸 Implementação de clone
    @Override
    public Item clone() {
        return new Item(this);
    }

    // 🔸 Representação textual do item
    @Override
    public String toString() {
        return nome + " (x" + quantidade + ") - " + descricao + " [" + efeito + "]";
    }
}
