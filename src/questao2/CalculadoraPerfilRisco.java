package questao2;

public class CalculadoraPerfilRisco {

    private EstrategiaCalculoRisco estrategia;

    public void definirEstrategia(EstrategiaCalculoRisco estrategia) {
        this.estrategia = estrategia;
    }

    public String calcularPerfil(double rendaMensal, double patrimonioTotal, int idade, double anosExperiencia) {
        if (estrategia == null) {
            throw new IllegalStateException("Estratégia de cálculo não foi definida.");
        }

        double pontuacao = estrategia.calcularPontuacao(rendaMensal, patrimonioTotal, idade, anosExperiencia);

        if (pontuacao >= 70) {
            return "Perfil de risco AGRESSIVO";
        } else if (pontuacao >= 40) {
            return "Perfil de risco MODERADO";
        } else {
            return "Perfil de risco CONSERVADOR";
        }
    }
}
