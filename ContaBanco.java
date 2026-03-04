import java.util.Scanner;
public class ContaBanco {
    // ===== CLASSE CLIENTE =====
    static class Cliente {
        private String nome;
        private String cpf;

        public Cliente(String nome, String cpf) {
            this.nome = nome;
            this.cpf = cpf;
        }

        public String getNome() {
            return nome;
        }

        public String getCpf() {
            return cpf;
        }
    }

    // ===== CLASSE CONTA BANCÁRIA =====
    static class ContaBancaria {
        private Cliente cliente;
        private double saldo;

        public ContaBancaria(Cliente cliente) {
            this.cliente = cliente;
            this.saldo = 0.0;
        }

        public void depositar(double valor) {
            if (valor > 0) {
                saldo += valor;
                System.out.println("Depósito realizado com sucesso!");
            } else {
                System.out.println("Valor inválido! O depósito deve ser maior que zero.");
            }
        }

        public void sacar(double valor) {
            if (valor > 0 && valor <= saldo) {
                saldo -= valor;
                System.out.println("Saque realizado com sucesso!");
            } else {
                System.out.println("Saldo insuficiente ou valor inválido!");
            }
        }

        public void consultarSaldo() {
            System.out.println("Cliente: " + cliente.getNome());
            System.out.println("Saldo atual: R$ " + saldo);
        }
    }
    public static void main(String[] args){

        Scanner teclado = new Scanner(System.in);

        System.out.println("=== Cadastro do Cliente: ===");
        System.out.print("Digite o seu nome:");
        String nome = teclado.nextLine();
        System.out.print("Digite o seu cpf:");
        String cpf = teclado.nextLine();

        Cliente cliente = new Cliente(nome, cpf);
        ContaBancaria conta = new ContaBancaria(cliente);

        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Consultar saldo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = teclado.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor para depósito: ");
                    double deposito = teclado.nextDouble();
                    conta.depositar(deposito);
                    break;

                case 2:
                    System.out.print("Digite o valor para saque: ");
                    double saque = teclado.nextDouble();
                    conta.sacar(saque);
                    break;

                case 3:
                    conta.consultarSaldo();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        teclado.close();

    }
}
