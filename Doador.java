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
        System.out.println("=== Doador ===");
        System.out.println("Nome: " + getNome());
        System.out.println("Dias de Atuação: " + getDiasAtuacao());
        System.out.println("Status: Doador Ativo");
        System.out.printf("Valor Doado Mensal: R$ %.2f%n", valorDoadoMensal);
    }
}
