package seminario;

import java.util.LinkedList;
import java.util.Queue;

class Entregador extends Usuario {
    private final Queue<Pedido> entregasPendentes; // Estrutura de dados: Fila

    public Entregador(String nome, String email) {
        super(nome, email);
        this.entregasPendentes = new LinkedList<>(); 
    }

    public void adicionarEntrega(Pedido pedido) {
        entregasPendentes.add(pedido);
    }

    @Override
    public void exibirInfo() {
        System.out.println("Entregador: " + getNome() + " | Email: " + getEmail());
    }
}
