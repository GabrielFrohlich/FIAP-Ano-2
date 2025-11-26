package entity.relatorio;

class Dashboard {
    private int id;
    private String analises;
    private String graficos;

    public void gerarAnalise() {
        System.out.println("Gerando análise do mercado...");
    }

    public void exibirGraficos() {
        System.out.println("Exibindo gráficos...");
    }
}
