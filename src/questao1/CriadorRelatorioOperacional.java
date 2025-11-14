package questao1;

public abstract class CriadorRelatorioOperacional {

    public abstract RelatorioOperacional criarRelatorio();

    public void executarRelatorio() {
        RelatorioOperacional relatorio = criarRelatorio();
        relatorio.prepararDados();
        relatorio.gerarConteudo();
        relatorio.exibir();
    }
}
