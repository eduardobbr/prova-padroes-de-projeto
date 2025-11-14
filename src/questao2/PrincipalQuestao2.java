package questao2;

public class PrincipalQuestao2 {

    public static void main(String[] args) {
        CalculadoraPerfilRisco calculadora = new CalculadoraPerfilRisco();

        double rendaMensal = 10000;
        double patrimonioTotal = 200000;
        int idade = 35;
        double anosExperiencia = 5;

        calculadora.definirEstrategia(new ModeloAgressivo());
        String perfilAgressivo = calculadora.calcularPerfil(rendaMensal, patrimonioTotal, idade, anosExperiencia);
        System.out.println(perfilAgressivo);

        calculadora.definirEstrategia(new ModeloModerado());
        String perfilModerado = calculadora.calcularPerfil(rendaMensal, patrimonioTotal, idade, anosExperiencia);
        System.out.println(perfilModerado);

        calculadora.definirEstrategia(new ModeloConservador());
        String perfilConservador = calculadora.calcularPerfil(rendaMensal, patrimonioTotal, idade, anosExperiencia);
        System.out.println(perfilConservador);
    }
}
