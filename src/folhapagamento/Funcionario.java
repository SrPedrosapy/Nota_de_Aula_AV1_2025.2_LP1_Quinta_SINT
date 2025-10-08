package folhapagamento;

public class Funcionario {
    String matricula, nome;
    double salarioBruto;

    public Funcionario(String matricula, String nome, double salarioBruto) {
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBruto = salarioBruto;
    }

    public double calcularInss() {
        return salarioBruto * 0.15;
    }

    public double calcularSalarioLiquido() {
        return salarioBruto - calcularInss();
    }

    public void exibirContracheque() {
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nome: " + nome);
        System.out.printf("Bruto: R$ %.2f | INSS: R$ %.2f | Líquido: R$ %.2f\n",
                salarioBruto, calcularInss(), calcularSalarioLiquido());
    }
}