package sistemahospitalar;

public class Medico {
    protected String nome;
    protected String crm;

    public Medico(String nome, String crm) {
        this.nome = nome;
        this.crm = crm;
    }

    public void exibirInfo() {
        System.out.println("Nome: " + nome);
        System.out.println("CRM: " + crm);
    }
}