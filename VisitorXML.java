package ExercicioVisitor;

public class VisitorXML implements Visitor {
    // Método Construtor da Classe
    public VisitorXML() {
    }

    // Implementação métodos de Conversão dos Relatórios para PDF
    public void visit(RelatorioTecnico r) {
        System.out.printf("Enviando Relatório Técnico %s.xml...\n", r.getTitulo());
    }

    public void visit(RelatorioFinanceiro r) {
        System.out.printf("Enviando Relatório Financeiro %s.xml...\n", r.getTitulo());
    }

    public void visit(RelatorioGerencial r) {
        System.out.printf("Enviando Relatório Gerencial %s.xml...\n", r.getTitulo());
    }
}
