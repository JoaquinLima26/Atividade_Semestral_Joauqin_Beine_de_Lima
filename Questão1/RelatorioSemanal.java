public class RelatorioSemanal extends RelatorioOperacional {

    @Override
    protected void buscarDados() {
        System.out.println("[SEMANAL] Buscando dados dos últimos 7 dias (rotas, custos, indicadores agregados)...");
    }

    @Override
    protected void priorizarMetricas() {
        System.out.println("[SEMANAL] Priorizando métricas de custo por rota e desempenho da frota...");
    }

    @Override
    protected void formatar() {
        System.out.println("[SEMANAL] Formatando em layout analítico com gráficos e comparações semanais...");
    }
}