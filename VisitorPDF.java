package ExercicioVisitor;

public class VisitorPDF implements Visitor {
    // Método Construtor da Classe
    public VisitorPDF() {
    }

    // Implementação métodos de Conversão dos Relatórios para PDF
    public void visit(RelatorioTecnico r) {
        System.out.printf("Enviando Relatório Técnico %s.pdf...\n", r.getTitulo());
    }

    public void visit(RelatorioFinanceiro r) {
        System.out.printf("Enviando Relatório Financeiro %s.pdf...\n", r.getTitulo());
    }

    public void visit(RelatorioGerencial r) {
        System.out.printf("Enviando Relatório Gerencial %s.pdf...\n", r.getTitulo());
    }
}
