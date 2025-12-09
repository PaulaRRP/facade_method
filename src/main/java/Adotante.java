public class Adotante {
    public boolean adotar() {
        return AdotanteFacade.verificarPendenciasAdocao(this);
    }
}