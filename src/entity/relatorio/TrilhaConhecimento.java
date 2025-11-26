package entity.relatorio;

public class TrilhaConhecimento {
    private int id;
    private String titulo;
    private String conteudo;
    private String nivel;

    public void iniciar() {
        System.out.println("Trilha " + titulo + " iniciada!");
    }

    public void concluir() {
        System.out.println("Trilha " + titulo + " concluída!");
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}