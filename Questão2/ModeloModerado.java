public class ModeloModerado implements EstrategiaRisco {

    @Override
    public double calcularRisco(DadosCliente dados) {
        // Exemplo: equilíbrio entre renda, patrimônio, idade e tolerância
        double base = 0.5 * dados.getToleranciaRisco()
                    + 0.3 * dados.getExperienciaEmAnos()
                    + 0.0003 * dados.getRendaMensal()
                    + 0.0004 * dados.getPatrimonio()
                    - 0.2 * (dados.getIdade() / 10.0);

        return Math.max(0.0, Math.min(100.0, base));
    }
}