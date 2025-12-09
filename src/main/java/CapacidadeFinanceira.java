public class CapacidadeFinanceira extends Setor {
    private static CapacidadeFinanceira capacidadeFinanceira = new CapacidadeFinanceira();

    private CapacidadeFinanceira() {};

    public static CapacidadeFinanceira getInstancia() {
        return capacidadeFinanceira;
    }
}