package questao1;

public class PrincipalQuestao1 {

    public static void main(String[] args) {
        CriadorRelatorioOperacional criadorDiario = new CriadorRelatorioDiario();
        CriadorRelatorioOperacional criadorSemanal = new CriadorRelatorioSemanal();

        System.out.println("=== Relatório Diário ===");
        criadorDiario.executarRelatorio();

        System.out.println("=== Relatório Semanal ===");
        criadorSemanal.executarRelatorio();
    }
}
