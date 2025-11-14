package questao2;

public class ModeloModerado implements EstrategiaCalculoRisco {

    @Override
    public double calcularPontuacao(double rendaMensal, double patrimonioTotal, int idade, double anosExperiencia) {
        double pontuacao = 0;
        pontuacao += (rendaMensal / 1000) * 3;
        pontuacao += (patrimonioTotal / 100000) * 8;
        pontuacao += anosExperiencia * 1.5;
        pontuacao -= idade * 0.1;

        System.out.println("Usando modelo moderado. Pontuação: " + pontuacao);
        return pontuacao;
    }
}
