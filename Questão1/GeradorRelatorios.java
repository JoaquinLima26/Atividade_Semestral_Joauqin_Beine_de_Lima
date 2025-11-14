public class GeradorRelatorios {

    public void gerar(RelatorioOperacional relatorio) {
        relatorio.gerarRelatorio();
        System.out.println("-------------------------------------------");
    }

    public static void main(String[] args) {
        GeradorRelatorios gerador = new GeradorRelatorios();

        RelatorioOperacional diario = new RelatorioDiario();
        RelatorioOperacional semanal = new RelatorioSemanal();

        gerador.gerar(diario);
        gerador.gerar(semanal);

    }
}