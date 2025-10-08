package sistemahospitalar;

public class ClinicoGeral extends Medico {
    public ClinicoGeral(String nome, String crm) {
        super(nome, crm);
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Especialidade: Clínico Geral");
    }


    public void atender() {
        System.out.println("Clínico Geral está atendendo o paciente.");
    }
}