/**
 * Classe principal de teste do sistema de gestão da ONG.
 * Prova que Encapsulamento, Herança e Composição funcionam em harmonia.
 */
public class SistemaMain {
    public static void main(String[] args) {

        // 1. Instanciando um Voluntário via Setters
        Voluntario voluntario = new Voluntario();
        voluntario.setNome("Almerinda");
        voluntario.setCpf("732.804.263-08"); // CPF fictício (apenas válido p/ algoritmo)
        voluntario.setDiasAtuacao(120);
        voluntario.setSetor("Aulas");

        // 2. Instanciando um Doador via Setters
        Doador doador = new Doador();
        doador.setNome("Francisco Apolo");
        doador.setCpf("888.988.055-43"); // CPF fictício (apenas válido p/ algoritmo)
        doador.setDiasAtuacao(90);
        doador.setValorDoadoMensal(250.00);

        // Demonstração da regra de negócio: valor negativo é rejeitado
        doador.setDiasAtuacao(-5); // será ignorado e exibirá aviso

        // 3. Instanciando um ProjetoSocial
        ProjetoSocial projeto = new ProjetoSocial();
        projeto.setNomeDoProjeto("Reforço Escolar Comunitário");
        projeto.setMetaImpacto(80);

        // 4. Atribuindo o voluntário como líder (Composição)
        projeto.setLider(voluntario);

        // 5. Provando que tudo funciona
        System.out.println(">>> RESUMO DOS MEMBROS <<<");
        voluntario.exibirResumo();
        doador.exibirResumo();
        System.out.println();

        projeto.iniciarProjeto();
    }
}
