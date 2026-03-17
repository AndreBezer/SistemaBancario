import Banco.Sistema;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nome;
        Double depositoInicial, dep, sac;
        int numeroConta;

        // Criação da conta
        System.out.print("Digite o numero da conta: ");
        numeroConta = sc.nextInt();

        System.out.print("Digite o nome do titular da conta: ");
        nome = sc.next();

        System.out.print("Digite o valor do deposito inicial: ");
        depositoInicial = sc.nextDouble();

        Sistema sis = new Sistema(numeroConta, nome, depositoInicial);

        // Deposito
        System.out.print("Digite o valor do deposito a ser feito: ");
        dep = sc.nextDouble();
        sis.Deposito(dep);

        System.out.println(sis);

        // Saque
        System.out.print("Digite o valor do saque a ser feito: ");
        sac = sc.nextDouble();
        sis.Saque(sac);

        System.out.println(sis);
    }
}