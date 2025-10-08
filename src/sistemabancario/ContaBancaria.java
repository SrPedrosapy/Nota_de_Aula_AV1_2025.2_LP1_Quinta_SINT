package sistemabancario;

public class ContaBancaria {
    String numeroConta, titular;
    double saldo = 0;

    public ContaBancaria(String numeroConta, String titular) {
        this.numeroConta = numeroConta;
        this.titular = titular;
    }

    public void consultarSaldo() {
        System.out.printf("Saldo: R$ %.2f\n", saldo);
    }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) saldo -= valor;
    }

    public void transferir(ContaBancaria destino, double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            destino.depositar(valor);
        }
    }
}