public class SistemaMain {

    public static void main(String[] args) {

        // 1. Instanciando Voluntários e preenchendo via Setters
        Voluntario voluntario1 = new Voluntario();
        voluntario1.setNome("Weyk");
        voluntario1.setCpf("999.999.999-99");
        voluntario1.setDiasAtuacao(120);
        voluntario1.setSetor("Aulas");

        Voluntario voluntario2 = new Voluntario();
        voluntario2.setNome("Junior");
        voluntario2.setCpf("999.999.999-99");
        voluntario2.setDiasAtuacao(90);
        voluntario2.setSetor("Logística");

        // 2. Instanciando Doadores e preenchendo via Setters
        Doador doador1 = new Doador();
        doador1.setNome("Wallison");
        doador1.setCpf("999.999.999-99");
        doador1.setDiasAtuacao(365);
        doador1.setValorDoadoMensal(250.00);

        Doador doador2 = new Doador();
        doador2.setNome("Willker");
        doador2.setCpf("999.999.999-99");
        doador2.setDiasAtuacao(180);
        doador2.setValorDoadoMensal(150.00);

        // Testando a regra de negócio: dias negativos devem ser rejeitados
        System.out.println("--- Teste de validação (dias negativos) ---");
        voluntario1.setDiasAtuacao(-10);
        System.out.println();

        // 3. Instanciando um ProjetoSocial
        ProjetoSocial projeto = new ProjetoSocial();
        projeto.setNomeDoProjeto("Educação para Todos");
        projeto.setMetaImpacto(500);

        // 4. Atribuindo o voluntário como líder do projeto (Composição)
        projeto.setLider(voluntario1);

        // 5. Exibindo resumos e iniciando o projeto
        System.out.println("--- Resumo dos Membros ---");
        voluntario1.exibirResumo();
        System.out.println();
        voluntario2.exibirResumo();
        System.out.println();
        doador1.exibirResumo();
        System.out.println();
        doador2.exibirResumo();
        System.out.println();
        projeto.iniciarProjeto();
    }
}
