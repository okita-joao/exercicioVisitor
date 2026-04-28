package exercicioVisitor;

public class RelatorioTecnico extends Relatorio{
    // Atributos de um Relatório Técnico
    private String objetivo;
    private String metodologia;
    private String resultados;
    private String conclusao;

    // Método Construtor da Classe
    public RelatorioTecnico(String titulo, String data, String objetivo, String metodologia, String resultados, String conclusao){
        super(titulo, data);
        this.setObjetivo(objetivo);
        this.setMetodologia(metodologia);
        this.setResultados(resultados);
        this.setConclusao(conclusao);
    }

    // Método Accept da Classe
    @Override
    public void accept(Visitor v){
        v.visit(this);
    }

    // #region Getters e Setters
    public void setObjetivo(String objetivo){
        this.objetivo = objetivo;
    }

    public String getObjetivo(){
        return this.objetivo;
    }

    public void setMetodologia(String metodologia){
        this.metodologia = metodologia;
    }

    public String getMetodologia(){
        return this.metodologia;
    }

    public void setResultados(String resultados){
        this.resultados = resultados;
    }

    public String getResultados(){
        return this.resultados;
    }

    public void setConclusao(String conclusao){
        this.conclusao = conclusao;
    }

    public String getConclusao(){
        return this.conclusao;
    }
    // #endregion
}
