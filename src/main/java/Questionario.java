public class Questionario extends Setor {
    private static Questionario questionario = new Questionario();

    private Questionario() {};

    public static Questionario getInstancia() {
        return questionario;
    }
}