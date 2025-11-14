public class ModeloConservador implements EstrategiaRisco {

    @Override
    public double calcularRisco(DadosCliente dados) {

        double base = 0.3 * dados.getToleranciaRisco()
                    + 0.2 * dados.getExperienciaEmAnos()
                    + 0.0001 * dados.getRendaMensal()
                    + 0.0006 * dados.getPatrimonio()
                    - 0.5 * (dados.getIdade() / 10.0);

        return Math.max(0.0, Math.min(100.0, base));
    }
}