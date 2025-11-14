package questao2;

public class ModeloModerado implements EstrategiaCalculoRisco {

    @Override
    public double calcularPontuacao(double rendaMensal, double patrimonioTotal, int idade, double anosExperiencia) {
        double pontuacao = 0;
        pontuacao += rendaMensal * 0.15;
        pontuacao += patrimonioTotal * 0.0003;
        pontuacao += anosExperiencia * 3;
        pontuacao -= idade * 0.2;
        System.out.println("Usando modelo moderado. Pontuação: " + pontuacao);
        return pontuacao;
    }
}
