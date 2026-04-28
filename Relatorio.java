package exercicioVisitor;

public abstract class Relatorio {
    // Atributos Gerais de qualquer relatório
    protected String titulo;
    protected String data;

    // Método Construtor Pai para as possíveis subclasses de Relatório
    protected Relatorio(String titulo, String data){
        this.setTitulo(titulo);
        this.setData(data);
    }

    // #region Getters e Setters
    public void setTitulo(String t){
        this.titulo = t;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public void setData(String data){
        this.data = data;
    }

    public String getData(){
        return this.data;
    }
    // #endregion

    abstract public void accept(Visitor v);
}
