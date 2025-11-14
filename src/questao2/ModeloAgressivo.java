package questao2;

public class ModeloAgressivo implements EstrategiaCalculoRisco {

    @Override
    public double calcularPontuacao(double rendaMensal, double patrimonioTotal, int idade, double anosExperiencia) {
        double pontuacao = 0;
        pontuacao += (rendaMensal / 1000) * 4;
        pontuacao += (patrimonioTotal / 100000) * 12;
        pontuacao += anosExperiencia * 2;
        pontuacao -= idade * 0.1;

        System.out.println("Usando modelo agressivo. Pontuação: " + pontuacao);
        return pontuacao;
    }
}
