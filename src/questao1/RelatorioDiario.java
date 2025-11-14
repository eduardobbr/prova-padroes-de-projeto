package questao1;

public class RelatorioDiario implements RelatorioOperacional {

    @Override
    public void prepararDados() {
        System.out.println("Relatório diário: buscando dados das últimas 24 horas.");
    }

    @Override
    public void gerarConteudo() {
        System.out.println("Relatório diário: priorizando métricas de entregas e atrasos do dia.");
    }

    @Override
    public void exibir() {
        System.out.println("Relatório diário: gerando saída em formato PDF simples.\n");
    }
}
