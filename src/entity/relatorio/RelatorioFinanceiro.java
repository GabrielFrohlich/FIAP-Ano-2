package entity.relatorio;

import java.time.LocalDate;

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
}
