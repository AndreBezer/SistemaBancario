package Banco;

import java.util.Scanner;

public class Sistema {
    private final int numeroConta;
    private  final int taxa = 5;
    private String nomeTitular;
    private Double depositoInicial, saldo;

    public Sistema(int numeroConta, String nomeTitular, Double depositoInicial){
        this.numeroConta = numeroConta;
        this.nomeTitular = nomeTitular;
        this.depositoInicial = depositoInicial;
    };

    public Sistema(int numeroConta, String nomeTitular){
        this.numeroConta = numeroConta;
        this.nomeTitular = nomeTitular;
        depositoInicial = 0.0;
    };

    public int getNumeroConta(){
        return numeroConta;
    }

    public String getNomeTitular(){
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular){
        this.nomeTitular = nomeTitular;
    }

    public Double getDepositoInicial() {
        return depositoInicial;
    }

    public void setDepositoInicial(Double depositoInicial) {
        this.depositoInicial = depositoInicial;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void setSaldo(Double saldo) {
        this.saldo = saldo + depositoInicial;
    }

    public void Deposito(double deposito){
        setSaldo(deposito);
    }

    public void Saque(double saque){
        if (saque > saldo + 1){
            System.out.print("Não foi possivel realizar o saque, saldo insufciente");
        }

        if (saque <= saldo){
            saldo = saldo - saque - taxa;
        }
    }

    public String toString() {
        return "Saldo atual: " + saldo;
    }
}
