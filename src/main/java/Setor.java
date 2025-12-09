import java.util.ArrayList;
import java.util.List;

public abstract class Setor {
    private List<Adotante> adotantesComPendencia = new ArrayList<Adotante>();

    public void addAdotantePendente(Adotante adotante) {
        this.adotantesComPendencia.add(adotante);
    }

    public boolean verificarAdotanteComPendencia(Adotante adotante) {
        return this.adotantesComPendencia.contains(adotante);
    }
}