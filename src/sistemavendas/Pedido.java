package sistemavendas;

public class Pedido {
    int numero;
    String data;
    double valorTotal;

    public Pedido(int numero, String data, double valorTotal) {
        this.numero = numero;
        this.data = data;
        this.valorTotal = valorTotal;
    }

    public int getNumero() {
        return numero;
    }

    public String getData() {
        return data;
    }

    public double getValorTotal() {
        return valorTotal;
    }
}