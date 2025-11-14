public class DadosCliente {
    private double rendaMensal;
    private double patrimonio;
    private int idade;
    private int experienciaEmAnos;
    private int toleranciaRisco;

    public DadosCliente(double rendaMensal, double patrimonio, int idade,
                        int experienciaEmAnos, int toleranciaRisco) {
        this.rendaMensal = rendaMensal;
        this.patrimonio = patrimonio;
        this.idade = idade;
        this.experienciaEmAnos = experienciaEmAnos;
        this.toleranciaRisco = toleranciaRisco;
    }

    public double getRendaMensal() {
        return rendaMensal;
    }

    public double getPatrimonio() {
        return patrimonio;
    }

    public int getIdade() {
        return idade;
    }

    public int getExperienciaEmAnos() {
        return experienciaEmAnos;
    }

    public int getToleranciaRisco() {
        return toleranciaRisco;
    }
}