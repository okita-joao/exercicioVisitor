package exercicioVisitor;

public class RelatorioGerencial extends Relatorio {
    // Atributos de um Relatório Gerencial
    private String resumoExecutivo;
    private String indicadores;
    private String analise;
    private String recomendacoes;

    // Construtor
    public RelatorioGerencial(String titulo, String data, String resumoExecutivo, String indicadores, String analise, String recomendacoes) {
        super(titulo, data);
        this.setResumoExecutivo(resumoExecutivo);
        this.setIndicadores(indicadores);
        this.setAnalise(analise);
        this.setRecomendacoes(recomendacoes);
    }

    // Visitor
    @Override
    public void accept(Visitor v) {
        v.visit(this);
    }

    // #region Getters e Setters

    public void setResumoExecutivo(String resumoExecutivo) {
        this.resumoExecutivo = resumoExecutivo;
    }

    public String getResumoExecutivo() {
        return this.resumoExecutivo;
    }

    public void setIndicadores(String indicadores) {
        this.indicadores = indicadores;
    }

    public String getIndicadores() {
        return this.indicadores;
    }

    public void setAnalise(String analise) {
        this.analise = analise;
    }

    public String getAnalise() {
        return this.analise;
    }

    public void setRecomendacoes(String recomendacoes) {
        this.recomendacoes = recomendacoes;
    }

    public String getRecomendacoes() {
        return this.recomendacoes;
    }

    // #endregion
}