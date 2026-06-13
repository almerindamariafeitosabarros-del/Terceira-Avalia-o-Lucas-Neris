/**
 * Superclasse base do sistema de gestão da ONG.
 * Demonstra ENCAPSULAMENTO: atributos privados acessados via getters/setters.
 */
public class MembroONG {
    private String nome;
    private String cpf;
    private int diasAtuacao;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getDiasAtuacao() {
        return diasAtuacao;
    }

    /**
     * Regra de negócio: não aceita valores negativos.
     * Se receber valor negativo, mantém o anterior e avisa.
     */
    public void setDiasAtuacao(int dias) {
        if (dias < 0) {
            System.out.println("[ERRO] Dias de atuação não pode ser negativo. Valor ignorado: " + dias);
            return;
        }
        this.diasAtuacao = dias;
    }

    /**
     * Comportamento base. Será sobrescrito pelas subclasses.
     */
    public void exibirResumo() {
        System.out.println("Membro: " + nome + " | Dias de atuação: " + diasAtuacao);
    }
}
