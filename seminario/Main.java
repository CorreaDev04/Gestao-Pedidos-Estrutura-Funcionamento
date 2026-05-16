package seminario;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Cliente> clientes = new ArrayList<>();
        List<Restaurante> restaurantes = new ArrayList<>();
        List<Entregador> entregadores = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Cadastrar Restaurante");
            System.out.println("3 - Cadastrar Entregador");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar o buffer

            switch (opcao) {
                case 1 -> {
                    System.out.print("Nome do cliente: ");
                    String nome = scanner.nextLine();
                    System.out.print("Email do cliente: ");
                    String email = scanner.nextLine();
                    Cliente cliente = new Cliente(nome, email);
                    clientes.add(cliente);
                    System.out.println("Cliente cadastrado com sucesso!");
                }
                case 2 -> {
                    System.out.print("Nome do restaurante: ");
                    String nome = scanner.nextLine();
                    System.out.print("Email do restaurante: ");
                    String email = scanner.nextLine();
                    Restaurante restaurante = new Restaurante(nome, email);

                    System.out.print("Quantos itens no cardápio? ");
                    int totalItens = scanner.nextInt();
                    scanner.nextLine();

                    for (int i = 0; i < totalItens; i++) {
                        System.out.print("Nome do item #" + (i + 1) + ": ");
                        String itemNome = scanner.nextLine();
                        System.out.print("Preço: ");
                        double preco = scanner.nextDouble();
                        scanner.nextLine();
                        restaurante.adicionarItem(new ItemCardapio(itemNome, preco));
                    }

                    restaurantes.add(restaurante);
                    System.out.println("Restaurante cadastrado com cardápio!");
                }
                case 3 -> {
                    System.out.print("Nome do entregador: ");
                    String nome = scanner.nextLine();
                    System.out.print("Email do entregador: ");
                    String email = scanner.nextLine();
                    Entregador entregador = new Entregador(nome, email);
                    entregadores.add(entregador);
                    System.out.println("Entregador cadastrado com sucesso!");
                }
                case 4 -> {
                    System.out.println("\n--- Clientes ---");
                    for (Cliente c : clientes) c.exibirInfo();

                    System.out.println("\n--- Restaurantes ---");
                    for (Restaurante r : restaurantes) {
                        r.exibirInfo();
                        for (ItemCardapio item : r.getCardapio()) {
                            System.out.println("   - " + item.getNome() + ": R$" + item.getPreco());
                        }
                    }

                    System.out.println("\n--- Entregadores ---");
                    for (Entregador e : entregadores) e.exibirInfo();
                }
                case 0 -> System.out.println("Encerrando programa...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
