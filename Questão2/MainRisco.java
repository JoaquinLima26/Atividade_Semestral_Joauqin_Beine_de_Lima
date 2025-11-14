public class MainRisco {

    public static void main(String[] args) {
        DadosCliente cliente = new DadosCliente(
                8000.0, 
                150000.0, 
                35, 
                5,  
                7  
        );

        CalculadoraPerfilRisco calculadora =
                new CalculadoraPerfilRisco(new ModeloModerado());

        double riscoModerado = calculadora.calcular(cliente);
        System.out.println("Risco (modelo moderado): " + riscoModerado);

        calculadora.setEstrategia(new ModeloAgressivo());
        double riscoAgressivo = calculadora.calcular(cliente);
        System.out.println("Risco (modelo agressivo): " + riscoAgressivo);

        calculadora.setEstrategia(new ModeloConservador());
        double riscoConservador = calculadora.calcular(cliente);
        System.out.println("Risco (modelo conservador): " + riscoConservador);
    }
}