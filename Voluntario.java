/**
 * Subclasse Voluntario.
 * Demonstra HERANÇA (extends MembroONG) e SOBRESCRITA (@Override).
 */
public class Voluntario extends MembroONG {
    private String setor;

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    @Override
    public void exibirResumo() {
        System.out.println("Voluntário: " + getNome()
                + " | Setor: " + setor
                + " | Dias de atuação: " + getDiasAtuacao());
    }
}
