import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double saldo = 1000.00; // Saldo inicial "fictício" do usuario
        int opcao = 0;

        System.out.println("--- BEM-VINDO AO BANCO ---");
         
             //Opcoes e informacoes de saldo
        while (opcao != 3) {
            System.out.println("\nSaldo atual: R$ " + saldo);
            System.out.println("1- Depositar | 2- Sacar | 3- Sair");
            System.out.print("Escolha uma opção: ");
            opcao = leitor.nextInt();

            if (opcao == 1) {
                System.out.print("Quanto deseja depositar? ");
                double deposito = leitor.nextDouble();
                saldo += deposito;
                System.out.println("Sucesso! Novo saldo: R$ " + saldo);
            } 
            else if (opcao == 2) {
                System.out.print("Quanto deseja sacar? ");
                double saque = leitor.nextDouble();
                if (saque <= saldo) {
                    saldo -= saque;
                    System.out.println("Saque realizado!");
                } else {
                    System.out.println("Saldo insuficiente!");
                }
            }
            // A opção 3 (Saida)
        }
        System.out.println("Banco encerrado. Até logo!");
    }
}
