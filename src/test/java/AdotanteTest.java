import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AdotanteTest {

    @Test
    void deveRetornarPendenciaQuestionarioAdocao() {
        Adotante adotante = new Adotante();
        Questionario.getInstancia().addAdotantePendente(adotante);
        assertEquals(false, adotante.adotar());
    }

    @Test
    void deveRetornarPendenciaComprovanteResidenciaAdocao() {
        Adotante adotante = new Adotante();
        ComprovanteResidencia.getInstancia().addAdotantePendente(adotante);
        assertEquals(false, adotante.adotar());
    }

    @Test
    void deveRetornarPendenciaCapacidadeFinanceiraAdocao() {
        Adotante adotante = new Adotante();
        CapacidadeFinanceira.getInstancia().addAdotantePendente(adotante);
        assertEquals(false, adotante.adotar());
    }

    @Test
    void deveRetornarPendenciaHistoricoAdocoesAdocao() {
        Adotante adotante = new Adotante();
        HistoricoAdocoes.getInstancia().addAdotantePendente(adotante);
        assertEquals(false, adotante.adotar());
    }

    @Test
    void deveRetornarAdotanteSemPendenciaAdocao() {
        Adotante adotante = new Adotante();
        assertEquals(true, adotante.adotar());
    }
}