public class AdotanteFacade {
    public static boolean verificarPendenciasAdocao(Adotante adotante) {
        if (Questionario.getInstancia().verificarAdotanteComPendencia(adotante)) {
            return false;
        }
        if (ComprovanteResidencia.getInstancia().verificarAdotanteComPendencia(adotante)) {
            return false;
        }
        if (CapacidadeFinanceira.getInstancia().verificarAdotanteComPendencia(adotante)) {
            return false;
        }
        if (HistoricoAdocoes.getInstancia().verificarAdotanteComPendencia(adotante)) {
            return false;
        }
        return true;
    }
}