import java.util.Scanner;

public class PrincipalContaCorrente {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Cliente cliente1 = new Cliente("Neto", "Sousa", "11111111111");
        Cliente cliente2 = new Cliente("Maria", "Silva", "22222222222");
        Cliente cliente3 = new Cliente("João", "Oliveira", "33333333333");

        ContaCorrente minhaConta = new ContaCorrente(1, cliente1, 500.0, "30/04/2026");
        ContaCorrente contaMaria = new ContaCorrente(2, cliente2, 300.0, "30/04/2026");
        ContaCorrente contaJoao = new ContaCorrente(3, cliente3, 200.0, "30/04/2026");

        int opcao = -1;

        do {
            System.out.println("\n===== MENU CONTA CORRENTE =====");
            System.out.println("Cliente logado: " + minhaConta.cliente.nome + " " + minhaConta.cliente.sobrenome);
            System.out.println("1 - Depositar na minha conta");
            System.out.println("2 - Sacar da minha conta");
            System.out.println("3 - Transferir para outro cliente");
            System.out.println("4 - Exibir extrato");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Opção inválida! Digite um número.");
                scanner.nextLine();
                opcao = -1;
                continue;
            }

            switch (opcao) {

                case 1:
                    try {
                        System.out.print("Digite o valor do depósito: R$ ");
                        double valorDeposito = scanner.nextDouble();
                        minhaConta.depositar(valorDeposito);
                    } catch (Exception e) {
                        System.out.println("Entrada inválida! Digite um número.");
                        scanner.nextLine();
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Digite o valor do saque: R$ ");
                        double valorSaque = scanner.nextDouble();
                        minhaConta.sacar(valorSaque);
                    } catch (Exception e) {
                        System.out.println("Entrada inválida! Digite um número.");
                        scanner.nextLine();
                    }
                    break;

                case 3:
                    System.out.println("\nEscolha para quem deseja transferir:");
                    System.out.println("1 - Maria Silva");
                    System.out.println("2 - João Oliveira");
                    System.out.print("Opção: ");

                    int destino;
                    try {
                        destino = scanner.nextInt();
                    } catch (Exception e) {
                        System.out.println("Opção inválida!");
                        scanner.nextLine();
                        break;
                    }

                    ContaCorrente contaDestino = null;

                    if (destino == 1) {
                        contaDestino = contaMaria;
                    } else if (destino == 2) {
                        contaDestino = contaJoao;
                    } else {
                        System.out.println("Cliente inválido.");
                        break;
                    }

                    try {
                        System.out.print("Digite o valor da transferência: R$ ");
                        double valorTransferencia = scanner.nextDouble();
                        minhaConta.transferir(contaDestino, valorTransferencia);
                    } catch (Exception e) {
                        System.out.println("Erro na transferência: " + e.getMessage());
                        scanner.nextLine();
                    }
                    break;

                case 4:
                    minhaConta.exibirExtrato();
                    contaMaria.exibirExtrato();
                    contaJoao.exibirExtrato();
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}


class Cliente {
    String nome;
    String sobrenome;
    String cpf;

    public Cliente(String nome, String sobrenome, String cpf) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.cpf = cpf;
    }
}


class ContaCorrente {

    int numero;
    Cliente cliente;
    double saldo;
    String data;

    public ContaCorrente(int numero, Cliente cliente, double saldo, String data) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = saldo;
        this.data = data;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito realizado com sucesso.");
        } else {
            System.out.println("Valor inválido para depósito.");
        }
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para saque.");
        } else if (saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque realizado com sucesso.");
        } else {
            System.out.println("Saldo insuficiente para saque.");
        }
        System.out.println("Saldo atual: R$ " + saldo);
    }

    public void transferir(ContaCorrente destino, double valor) throws Exception {
    if (valor <= 0) {
        throw new Exception("Valor inválido para transferência.");
    }

    if (saldo < valor) {
        throw new Exception("Saldo insuficiente para a transação.");
    }

    this.saldo -= valor;
    destino.saldo += valor;

    System.out.println("Transferência realizada com sucesso.");
    System.out.println("Destinatário: " + destino.cliente.nome + " " + destino.cliente.sobrenome);


    System.out.println("Seu saldo atual: R$ " + this.saldo);
    System.out.println("Saldo de " + destino.cliente.nome + ": R$ " + destino.saldo);
    }

    public void exibirExtrato() {
        System.out.println("\n--- EXTRATO ---");
        System.out.println("Conta: " + numero);
        System.out.println("Cliente: " + cliente.nome + " " + cliente.sobrenome);
        System.out.println("CPF: " + cliente.cpf);
        System.out.println("Data: " + data);
        System.out.println("Saldo: R$ " + saldo);
    }
}