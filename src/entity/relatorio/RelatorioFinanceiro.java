package entity.relatorio;

import java.time.LocalDate;
import java.util.List;

public class RelatorioFinanceiro {
    private int id;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String conteudo;

    public RelatorioFinanceiro(int id, LocalDate dataInicio, LocalDate dataFim, String conteudo) {
        this.id = id;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.conteudo = conteudo;
    }

    public int getId() {
        return id;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public void gerarPDF() {
        System.out.println("Gerando relatório em PDF...");
    }

    public void exportarCSV() {
        System.out.println("Exportando relatório em CSV...");
    }

    @Override
    public String toString() {
        return "entity.relatorio.RelatorioFinanceiro {" +
                "id=" + id +
                ", dataInicio=" + dataInicio +
                ", dataFim=" + dataFim +
                ", conteudo='" + conteudo + '\'' +
                '}';
    }

    public void exportarTXT(List<String> linhas) {
        try {
            java.nio.file.Path caminho = java.nio.file.Paths.get("relatorio_financeiro.txt");
            java.nio.file.Files.write(caminho, linhas);
            System.out.println("📄 Relatório gerado em relatorio_financeiro.txt");
        } catch (Exception e) {
            System.out.println("Erro ao gerar arquivo: " + e.getMessage());
        }
    }
}
