package questao2;

public class ModeloAgressivo implements EstrategiaCalculoRisco {

    @Override
    public double calcularPontuacao(double rendaMensal, double patrimonioTotal, int idade, double anosExperiencia) {
        double pontuacao = 0;
        pontuacao += rendaMensal * 0.2;
        pontuacao += patrimonioTotal * 0.0005;
        pontuacao += anosExperiencia * 5;
        pontuacao -= idade * 0.3;
        System.out.println("Usando modelo agressivo. Pontuação: " + pontuacao);
        return pontuacao;
    }
}
