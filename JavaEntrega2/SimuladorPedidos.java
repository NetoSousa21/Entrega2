import java.util.ArrayList;
import java.util.Scanner;

public class SimuladorPedidos {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Produto> produtos = new ArrayList<>();
        ArrayList<Cliente> clientes = new ArrayList<>();
        ArrayList<Pedido> pedidos = new ArrayList<>();

        int opcao = -1;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Adicionar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Adicionar cliente");
            System.out.println("4 - Criar pedido");
            System.out.println("5 - Reservar pedido");
            System.out.println("6 - Pagar pedido");
            System.out.println("7 - Cancelar pedido");
            System.out.println("8 - Relatório");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Entrada inválida!");
                scanner.nextLine();
                continue;
            }

            switch (opcao) {

                case 1:
                    System.out.print("SKU: ");
                    String sku = scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = scanner.nextLine();

                    double preco = 0;
                    int estoque = 0;

                    try {
                        System.out.print("Preço: ");
                        preco = scanner.nextDouble();

                        System.out.print("Estoque: ");
                        estoque = scanner.nextInt();
                        scanner.nextLine();

                    } catch (Exception e) {
                        System.out.println("Erro: valores inválidos.");
                        scanner.nextLine();
                        break;
                    }

                    produtos.add(new Produto(sku, nome, categoria, preco, estoque));
                    System.out.println("Produto cadastrado.");
                    break;

                case 2:
                    for (Produto p : produtos) {
                        p.exibir();
                    }
                    break;

                case 3:
                    System.out.print("Nome do cliente: ");
                    String nomeCliente = scanner.nextLine();
                    clientes.add(new Cliente(nomeCliente));
                    System.out.println("Cliente cadastrado.");
                    break;

                case 4:
                    if (clientes.isEmpty() || produtos.isEmpty()) {
                        System.out.println("Cadastre cliente e produto primeiro.");
                        break;
                    }

                    for (int i = 0; i < clientes.size(); i++) {
                        System.out.println(i + " - " + clientes.get(i).nome);
                    }

                    int clienteIndex;

                    try {
                        System.out.print("Escolha cliente: ");
                        clienteIndex = scanner.nextInt();

                        if (clienteIndex < 0 || clienteIndex >= clientes.size()) {
                            System.out.println("Cliente inválido.");
                            break;
                        }

                    } catch (Exception e) {
                        System.out.println("Entrada inválida.");
                        scanner.nextLine();
                        break;
                    }

                    Pedido pedido = new Pedido(clientes.get(clienteIndex));

                    int continuar;

                    do {
                        for (int i = 0; i < produtos.size(); i++) {
                            System.out.println(i + " - " + produtos.get(i).nome + " (Estoque: " + produtos.get(i).estoque + ")");
                        }

                        int prodIndex;
                        int qtd;

                        try {
                            System.out.print("Escolha produto: ");
                            prodIndex = scanner.nextInt();

                            if (prodIndex < 0 || prodIndex >= produtos.size()) {
                                System.out.println("Produto inválido.");
                                break;
                            }

                            System.out.print("Quantidade: ");
                            qtd = scanner.nextInt();

                        } catch (Exception e) {
                            System.out.println("Entrada inválida.");
                            scanner.nextLine();
                            break;
                        }

                        pedido.adicionarItem(produtos.get(prodIndex), qtd);

                        System.out.print("Adicionar mais? (1-Sim / 0-Não): ");
                        continuar = scanner.nextInt();

                    } while (continuar == 1);

                    pedidos.add(pedido);
                    System.out.println("Pedido criado. ID: " + (pedidos.size() - 1));
                    break;

                case 5:
                    try {
                        System.out.print("ID do pedido: ");
                        int id = scanner.nextInt();

                        if (id < 0 || id >= pedidos.size()) {
                            System.out.println("Pedido inválido.");
                            break;
                        }

                        pedidos.get(id).reservarEstoque();

                    } catch (Exception e) {
                        System.out.println("Erro de entrada.");
                        scanner.nextLine();
                    }
                    break;

                case 6:
                    try {
                        System.out.print("ID do pedido: ");
                        int id = scanner.nextInt();

                        if (id < 0 || id >= pedidos.size()) {
                            System.out.println("Pedido inválido.");
                            break;
                        }

                        pedidos.get(id).pagarPedido();

                    } catch (Exception e) {
                        System.out.println("Erro de entrada.");
                        scanner.nextLine();
                    }
                    break;

                case 7:
                    try {
                        System.out.print("ID do pedido: ");
                        int id = scanner.nextInt();

                        if (id < 0 || id >= pedidos.size()) {
                            System.out.println("Pedido inválido.");
                            break;
                        }

                        pedidos.get(id).cancelarPedido();

                    } catch (Exception e) {
                        System.out.println("Erro de entrada.");
                        scanner.nextLine();
                    }
                    break;

                case 8:
                    gerarRelatorio(pedidos, produtos);
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    public static void gerarRelatorio(ArrayList<Pedido> pedidos, ArrayList<Produto> produtos) {

        double total = 0;

        for (Pedido p : pedidos) {
            if (p.status.equals("PAID")) {
                total += p.calcularTotal();
            }
        }

        System.out.println("Faturamento total: R$ " + total);

        for (Produto p : produtos) {
            System.out.println(p.nome + " | Estoque: " + p.estoque);
        }
    }
}

class Produto {
    String sku, nome, categoria;
    double preco;
    int estoque;

    public Produto(String sku, String nome, String categoria, double preco, int estoque) {
        this.sku = sku;
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void exibir() {
        System.out.println(nome + " | R$ " + preco + " | Estoque: " + estoque);
    }
}

class Cliente {
    String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }
}

class ItemPedido {
    Produto produto;
    int quantidade;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }
}

class Pedido {

    Cliente cliente;
    ArrayList<ItemPedido> itens = new ArrayList<>();
    String status = "CREATED";

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
    }

    public void adicionarItem(Produto p, int qtd) {
        itens.add(new ItemPedido(p, qtd));
    }

    public void reservarEstoque() {

        for (ItemPedido item : itens) {
            if (item.quantidade > item.produto.estoque) {
                status = "FAILED";
                System.out.println("Estoque insuficiente.");
                return;
            }
        }

        for (ItemPedido item : itens) {
            item.produto.estoque -= item.quantidade;
        }

        status = "RESERVED";
        System.out.println("Pedido reservado.");
    }

    public void pagarPedido() {
        if (status.equals("RESERVED")) {
            status = "PAID";
            System.out.println("Pedido pago. Total: R$ " + calcularTotal());
        } else {
            System.out.println("Pedido não pode ser pago.");
        }
    }

    public void cancelarPedido() {

        if (status.equals("RESERVED")) {
            for (ItemPedido item : itens) {
                item.produto.estoque += item.quantidade;
            }
            System.out.println("Pedido cancelado e estoque devolvido.");
        }

        status = "CANCELED";
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.produto.preco * item.quantidade;
        }
        return total;
    }
}