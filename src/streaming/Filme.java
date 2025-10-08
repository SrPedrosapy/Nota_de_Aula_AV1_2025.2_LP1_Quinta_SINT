package streaming;

public class Filme {
    private String nome, genero;
    private int ano, duracao;
    private int somaNotas = 0, qtdAvaliacoes = 0;

    public Filme(String nome, String genero, int ano, int duracao) {
        this.nome = nome;
        this.genero = genero;
        this.ano = ano;
        this.duracao = duracao;
    }

    public void exibirDetalhes() {
        System.out.println("Nome: " + nome);
        System.out.println("Gênero: " + genero);
        System.out.println("Ano: " + ano);
        System.out.println("Duração: " + duracao + " minutos");
    }

    public void avaliar(int nota) {
        if (nota >= 0 && nota <= 10) {
            somaNotas += nota;
            qtdAvaliacoes++;
        } else {
            System.out.println("Nota inválida. Use de 0 a 10.");
        }
    }

    public double calcularMediaAvaliacoes() {
        if (qtdAvaliacoes == 0) return 0;
        return (double) somaNotas / qtdAvaliacoes;
    }
}