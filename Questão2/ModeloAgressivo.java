public class ModeloAgressivo implements EstrategiaRisco {

    @Override
    public double calcularRisco(DadosCliente dados) {

        double base = 0.7 * dados.getToleranciaRisco()
                    + 0.4 * dados.getExperienciaEmAnos()
                    + 0.0005 * dados.getRendaMensal()
                    + 0.0002 * dados.getPatrimonio();

        return Math.min(100.0, base);
    }
}