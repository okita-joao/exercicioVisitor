package ExercicioVisitor;

import java.util.List;
import java.util.ArrayList;

public class Main {
    static public void main(String[] args) {
        List<Relatorio> relatorios = new ArrayList<>();

        RelatorioTecnico rt = new RelatorioTecnico(
                "Relatório Técnico de Implementação",
                "30/04/2026",
                "Substituir o servidor legado por infraestrutura em nuvem.",
                "Utilização de metodologias ágeis, migração de dados e testes de carga.",
                "Tempo de resposta do sistema reduzido em 30% após a virada de chave.",
                "O projeto foi concluído com sucesso e está operando dentro dos parâmetros esperados.");

        RelatorioFinanceiro rf = new RelatorioFinanceiro(
                "Relatório Financeiro do Primeiro Trimestre",
                "30/04/2026",
                15000.50, // Receitas
                12000.00, // Despesas
                "1º Trimestre");

        RelatorioGerencial rg = new RelatorioGerencial(
                "Relatório Gerencial Trimestral",
                "30/04/2026",
                "Resumo das operações e desempenho do período.",
                "Aumento de 15% nas vendas e melhora no suporte.",
                "Análise positiva sobre a produtividade e otimização de custos.",
                "Recomendação de expansão de investimentos no setor de marketing.");

        relatorios.add(rt);
        relatorios.add(rf);
        relatorios.add(rg);

        List<Visitor> visitantes = new ArrayList<>();
        visitantes.add(new VisitorPDF());
        visitantes.add(new VisitorXML());
        visitantes.add(new VisitorHTML());
        visitantes.add(new VisitorXLSX());

        for (Relatorio r : relatorios) {
            for (Visitor visitor : visitantes) {
                r.accept(visitor);
            }
        }
    }
}
