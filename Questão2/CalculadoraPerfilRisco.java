public class CalculadoraPerfilRisco {

    private EstrategiaRisco estrategia;

    public CalculadoraPerfilRisco(EstrategiaRisco estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(EstrategiaRisco estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(DadosCliente dados) {
        if (estrategia == null) {
            throw new IllegalStateException("Estratégia de risco não configurada.");
        }
        return estrategia.calcularRisco(dados);
    }
}