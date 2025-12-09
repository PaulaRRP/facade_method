public class ComprovanteResidencia extends Setor {
    private static ComprovanteResidencia comprovanteResidencia = new ComprovanteResidencia();

    private ComprovanteResidencia() {};

    public static ComprovanteResidencia getInstancia() {
        return comprovanteResidencia;
    }
}