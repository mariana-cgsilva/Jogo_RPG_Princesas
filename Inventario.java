import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventario implements Cloneable {

    private List<Item> itens;

    // 🔸 Construtor padrão
    public Inventario() {
        this.itens = new ArrayList<>();
    }

    // 🔸 Construtor de cópia
    public Inventario(Inventario outro) {
        this.itens = new ArrayList<>();
        for (Item item : outro.itens) {
            this.itens.add(item.clone());
        }
    }

    // 🔸 Adiciona item ao inventário (soma quantidade se já existir)
    public void adicionarItem(Item novoItem) {
        for (Item item : itens) {
            if (item.equals(novoItem)) {
                item.adicionarQuantidade(novoItem.getQuantidade());
                return;
            }
        }
        itens.add(novoItem.clone());
    }

    // 🔸 Remove item do inventário
    public boolean removerItem(String nomeItem, int quantidade) {
        for (Item item : itens) {
            if (item.getNome().equalsIgnoreCase(nomeItem)) {
                if (item.getQuantidade() >= quantidade) {
                    item.setQuantidade(item.getQuantidade() - quantidade);
                    if (item.getQuantidade() == 0) {
                        itens.remove(item);
                    }
                    return true;
                }
            }
        }
        return false; // não encontrou ou quantidade insuficiente
    }

    // 🔸 Retorna lista ordenada de itens
    public List<Item> listarItensOrdenados() {
        List<Item> copia = new ArrayList<>(itens);
        Collections.sort(copia);
        return copia;
    }

    // 🔸 Busca um item pelo nome
    public Item buscarItem(String nome) {
        for (Item item : itens) {
            if (item.getNome().equalsIgnoreCase(nome)) {
                return item;
            }
        }
        return null;
    }

    // 🔸 Clona o inventário (cópia profunda)
    @Override
    public Inventario clone() {
        return new Inventario(this);
    }

    // 🔸 Representação textual do inventário
    @Override
    public String toString() {
        if (itens.isEmpty()) {
            return "Inventário vazio.";
        }
        StringBuilder sb = new StringBuilder("📦 Inventário:\n");
        for (Item item : listarItensOrdenados()) {
            sb.append("- ").append(item.toString()).append("\n");
        }
        return sb.toString();
    }
}
