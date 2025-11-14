package questao2;

public class ModeloConservador implements EstrategiaCalculoRisco {

    @Override
    public double calcularPontuacao(double rendaMensal, double patrimonioTotal, int idade, double anosExperiencia) {
        double pontuacao = 0;
        pontuacao += (rendaMensal / 1000) * 2;
        pontuacao += (patrimonioTotal / 100000) * 5;
        pontuacao += anosExperiencia * 1;
        pontuacao -= idade * 0.1;

        System.out.println("Usando modelo conservador. Pontuação: " + pontuacao);
        return pontuacao;
    }
}
