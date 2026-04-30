package ExercicioVisitor;

public class VisitorHTML implements Visitor {
    // Método Construtor da Classe
    public VisitorHTML() {
    }

    // Implementação métodos de Conversão dos Relatórios para PDF
    public void visit(RelatorioTecnico r) {
        System.out.printf("Enviando Relatório Técnico %s.html...\n", r.getTitulo());
    }

    public void visit(RelatorioFinanceiro r) {
        System.out.printf("Enviando Relatório Financeiro %s.html...\n", r.getTitulo());
    }

    public void visit(RelatorioGerencial r) {
        System.out.printf("Enviando Relatório Gerencial %s.html...\n", r.getTitulo());
    }
}
