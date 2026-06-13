/**
 * Classe ProjetoSocial.
 * Demonstra COMPOSIÇÃO (relação TEM-UM): um projeto TEM um voluntário líder.
 */
public class ProjetoSocial {
    private String nomeDoProjeto;
    private int metaImpacto;
    private Voluntario lider; // composição: TEM-UM voluntário

    public String getNomeDoProjeto() {
        return nomeDoProjeto;
    }

    public void setNomeDoProjeto(String nomeDoProjeto) {
        this.nomeDoProjeto = nomeDoProjeto;
    }

    public int getMetaImpacto() {
        return metaImpacto;
    }

    public void setMetaImpacto(int metaImpacto) {
        this.metaImpacto = metaImpacto;
    }

    public Voluntario getLider() {
        return lider;
    }

    public void setLider(Voluntario lider) {
        this.lider = lider;
    }

    /**
     * Inicia o projeto exibindo líder e setor.
     * Protege contra líder não atribuído.
     */
    public void iniciarProjeto() {
        if (lider == null) {
            System.out.println("[ERRO] Projeto '" + nomeDoProjeto + "' não pode iniciar sem um líder.");
            return;
        }
        System.out.println("==============================================");
        System.out.println("Projeto '" + nomeDoProjeto + "' iniciado!");
        System.out.println("Meta de impacto: atender " + metaImpacto + " pessoas.");
        System.out.println("Líder responsável: " + lider.getNome() + " (Setor: " + lider.getSetor() + ")");
        System.out.println("==============================================");
    }
}
