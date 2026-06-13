/**
 * Subclasse Doador.
 * Demonstra HERANÇA (extends MembroONG) e SOBRESCRITA (@Override).
 */
public class Doador extends MembroONG {
    private double valorDoadoMensal;

    public double getValorDoadoMensal() {
        return valorDoadoMensal;
    }

    public void setValorDoadoMensal(double valorDoadoMensal) {
        this.valorDoadoMensal = valorDoadoMensal;
    }

    @Override
    public void exibirResumo() {
        System.out.println("Doador: " + getNome()
                + " | Status: Doador Ativo"
                + " | Valor mensal: R$ " + String.format("%.2f", valorDoadoMensal));
    }
}
