public abstract class RelatorioOperacional {

    public final void gerarRelatorio() {
        buscarDados();
        priorizarMetricas();
        formatar();
        exportar();
    }

    protected abstract void buscarDados();
    protected abstract void priorizarMetricas();
    protected abstract void formatar();

    protected void exportar() {
        System.out.println("Exportando relatório em formato padrão (PDF).");
    }
}