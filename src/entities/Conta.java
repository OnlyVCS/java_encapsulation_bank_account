package entities;

public class Conta {
    private int id;
    private String titular;
    private double saldo;

    public Conta(int id, String titular, double saldo) {
        this.id = id;
        this.titular = titular;
        depositar(saldo);
    }

    public Conta(int id, String titular) {
        this.id = id;
        this.titular = titular;
        this.saldo = saldo;
    }

    public int getId() {
        return id;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double saldo) {
        this.saldo += saldo;
    }

    public void sacar(double saldo) {
        this.saldo -= (saldo + 5); //5 de taxa
    }

    public String toString() {
        return "Account " + id + ", Holder: " + titular + ", Balance: $" + String.format("%.2f",saldo);
    }
}
