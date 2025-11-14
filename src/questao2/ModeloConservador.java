package questao2;

public class ModeloConservador implements EstrategiaCalculoRisco {

    @Override
    public double calcularPontuacao(double rendaMensal, double patrimonioTotal, int idade, double anosExperiencia) {
        double pontuacao = 0;
        pontuacao += rendaMensal * 0.1;
        pontuacao += patrimonioTotal * 0.0001;
        pontuacao += anosExperiencia * 1.5;
        pontuacao -= idade * 0.1;
        System.out.println("Usando modelo conservador. Pontuação: " + pontuacao);
        return pontuacao;
    }
}
