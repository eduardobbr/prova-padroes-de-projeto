package questao1;

public class CriadorRelatorioDiario extends CriadorRelatorioOperacional {

    @Override
    public RelatorioOperacional criarRelatorio() {
        return new RelatorioDiario();
    }
}
