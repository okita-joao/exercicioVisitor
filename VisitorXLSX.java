package ExercicioVisitor;

public class VisitorXLSX implements Visitor {
    // Método Construtor da Classe
    public VisitorXLSX() {
    }

    // Implementação métodos de Conversão dos Relatórios para PDF
    public void visit(RelatorioTecnico r) {
        System.out.printf("Enviando Relatório Técnico %s.xlsx...\n", r.getTitulo());
    }

    public void visit(RelatorioFinanceiro r) {
        System.out.printf("Enviando Relatório Financeiro %s.xlsx...\n", r.getTitulo());
    }

    public void visit(RelatorioGerencial r) {
        System.out.printf("Enviando Relatório Gerencial %s.xlsx...\n", r.getTitulo());
    }
}
