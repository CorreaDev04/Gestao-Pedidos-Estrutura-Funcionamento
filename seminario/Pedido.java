package seminario;

import java.util.ArrayList;
import java.util.List;

class Pedido {
    private final int id;
    private final Cliente cliente;
    private final Restaurante restaurante;
    private final List<ItemCardapio> itens; // Lista
    private String status;

    public Pedido(int id, Cliente cliente, Restaurante restaurante) {
        this.id = id;
        this.cliente = cliente;
        this.restaurante = restaurante;
        this.itens = new ArrayList<>();
        this.status = "Pendente";
    }

    public void adicionarItem(ItemCardapio item) {
        itens.add(item);
    }

    public void removerItem(ItemCardapio item) {
        itens.remove(item);
    }

    public void substituirItem(int index, ItemCardapio novoItem) {
        if (index >= 0 && index < itens.size()) {
            itens.set(index, novoItem);
        }
    }

    public List<ItemCardapio> getItens() {
        return itens;
    }

    public void atualizarStatus(String status) {
        this.status = status;
    }

    public void exibirDetalhes() {
        System.out.println("Pedido #" + id + " | Cliente: " + cliente.getNome()
            + " | Restaurante: " + restaurante.getNome() + " | Status: " + status);
        System.out.println("Itens do pedido:");
        for (ItemCardapio item : itens) {
            System.out.println("- " + item.getNome() + " R$" + item.getPreco());
        }
    }
}
