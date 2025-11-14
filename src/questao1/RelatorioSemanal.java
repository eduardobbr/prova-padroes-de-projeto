package questao1;

public class RelatorioSemanal implements RelatorioOperacional {

    @Override
    public void prepararDados() {
        System.out.println("Relatório semanal: agregando dados dos últimos 7 dias.");
    }

    @Override
    public void gerarConteudo() {
        System.out.println("Relatório semanal: priorizando métricas de tendência, custo e produtividade.");
    }

    @Override
    public void exibir() {
        System.out.println("Relatório semanal: gerando saída em formato planilha consolidada.\n");
    }
}
