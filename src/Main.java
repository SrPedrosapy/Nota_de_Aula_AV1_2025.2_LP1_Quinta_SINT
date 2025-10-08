//Professora, tentei fazer um main onde roda todas as atividades//

import folhapagamento.Funcionario;
import sistemabancario.ContaBancaria;
import streaming.Filme;
import sistemahospitalar.*;
import sistemavendas.*;

public class Main {
    public static void main(String[] args) {

        Funcionario f = new Funcionario("001", "Lucas", 3000);
        f.exibirContracheque();


        ContaBancaria c1 = new ContaBancaria("123", "João");
        ContaBancaria c2 = new ContaBancaria("456", "Ana");
        c1.depositar(500);
        c1.transferir(c2, 200);
        c2.consultarSaldo();


        Filme filme = new Filme("Avatar", "Aventura", 2009, 160);
        filme.avaliar(9);
        filme.avaliar(8);
        filme.exibirDetalhes();
        System.out.printf("Média: %.2f\n", filme.calcularMediaAvaliacoes());


        ClinicoGeral cg = new ClinicoGeral("Dr. Clara", "CRM001");
        cg.exibirInfo();
        cg.atender();


        Cliente cliente = new Cliente("Pedro", "123.456.789-00");
        Vendedor vendedor = new Vendedor("Maria", "M001");
        Pedido pedido = new Pedido(1, "08/10/2025", 250.0);
        System.out.println("Pedido nº " + pedido.getNumero() + " emitido com sucesso!");
    }
}