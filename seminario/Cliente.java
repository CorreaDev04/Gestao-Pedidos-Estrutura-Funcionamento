package seminario;

import java.util.ArrayList;
import java.util.List;


class Cliente extends Usuario {
    private List<Pedido> pedidos;

    public Cliente(String nome, String email) {
        super(nome, email);
        this.pedidos = new ArrayList<>();
    }

    public void adicionarPedido(Pedido pedido) {
        pedidos.add(pedido);
    }

    public void removerPedido(Pedido pedido) {
        pedidos.remove(pedido);
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    @Override
    public void exibirInfo() {
        System.out.println("Cliente: " + getNome() + " | Email: " + getEmail());
    }
}
