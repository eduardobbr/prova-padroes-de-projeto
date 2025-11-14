package questao1;

public class CriadorRelatorioSemanal extends CriadorRelatorioOperacional {

    @Override
    public RelatorioOperacional criarRelatorio() {
        return new RelatorioSemanal();
    }
}
