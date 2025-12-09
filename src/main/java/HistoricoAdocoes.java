public class HistoricoAdocoes extends Setor {
    private static HistoricoAdocoes historicoAdocoes = new HistoricoAdocoes();

    private HistoricoAdocoes() {};

    public static HistoricoAdocoes getInstancia() {
        return historicoAdocoes;
    }
}