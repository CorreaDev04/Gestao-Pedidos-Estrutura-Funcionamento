package seminario;

import java.util.ArrayList;
import java.util.List;

class Restaurante extends Usuario {
    private final List<ItemCardapio> cardapio;

    public Restaurante(String nome, String email) {
        super(nome, email);
        this.cardapio = new ArrayList<>();
    }

    public void adicionarItem(ItemCardapio item) {
        cardapio.add(item);
    }

    public void removerItemCardapio(ItemCardapio item) {
        cardapio.remove(item);
    }

    public void editarItemCardapio(int index, String novoNome, double novoPreco) {
        if (index >= 0 && index < cardapio.size()) {
            cardapio.set(index, new ItemCardapio(novoNome, novoPreco));
        }
    }

    public List<ItemCardapio> getCardapio() {
        return cardapio;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Restaurante: " + getNome() + " | Email: " + getEmail());
    }
}
