package exercicioVisitor;

public class RelatorioFinanceiro extends Relatorio {
    // Atributos de um Relatório Financeiro
    private double receitas;
    private double despesas;
    private double lucro;
    private String periodo;

    // Construtor
    public RelatorioFinanceiro(String titulo, String data, double receitas, double despesas, String periodo) {
        super(titulo, data);
        this.setReceitas(receitas);
        this.setDespesas(despesas);
        this.setLucro(receitas - despesas);
        this.setPeriodo(periodo);
    }

    // Visitor
    @Override
    public void accept(Visitor v) {
        v.visit(this);
    }

    // #region Getters e Setters

    public void setReceitas(double receitas) {
        this.receitas = receitas;
    }

    public double getReceitas() {
        return this.receitas;
    }

    public void setDespesas(double despesas) {
        this.despesas = despesas;
    }

    public double getDespesas() {
        return this.despesas;
    }

    public void setLucro(double lucro) {
        this.lucro = lucro;
    }

    public double getLucro() {
        return this.lucro;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getPeriodo() {
        return this.periodo;
    }

    // #endregion
}