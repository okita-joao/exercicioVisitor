package exercicioVisitor;

public interface Visitor {
    public void visit(RelatorioTecnico r);
    public void visit(RelatorioFinanceiro r);
    public void visit(RelatorioGerencial r);
}
