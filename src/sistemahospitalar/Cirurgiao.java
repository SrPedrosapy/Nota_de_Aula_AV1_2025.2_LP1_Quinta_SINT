package sistemahospitalar;

public class Cirurgiao extends Medico {
    public Cirurgiao(String nome, String crm) {
        super(nome, crm);
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Especialidade: Cirurgião");
    }
}