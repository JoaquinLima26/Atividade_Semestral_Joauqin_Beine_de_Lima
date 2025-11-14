public class RelatorioDiario extends RelatorioOperacional {

    @Override
    protected void buscarDados() {
        System.out.println("[DIÁRIO] Buscando dados das últimas 24 horas (rotas, entregas, atrasos)...");
    }

    @Override
    protected void priorizarMetricas() {
        System.out.println("[DIÁRIO] Priorizando métricas de produtividade e entregas do dia...");
    }

    @Override
    protected void formatar() {
        System.out.println("[DIÁRIO] Formatando em layout compacto para operação diária...");
    }
}