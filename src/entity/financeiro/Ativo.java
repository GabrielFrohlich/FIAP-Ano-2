package entity.financeiro;

import java.util.ArrayList;
import java.util.List;

public class Ativo {
    private int id;
    private String nome;
    private String sigla;
    private double precoAtual;
    private List<Double> historicoPrecos;

    public Ativo(int id, String nome, String sigla, double precoAtual) {
        this.id = id;
        this.nome = nome;
        this.sigla = sigla;
        this.precoAtual = precoAtual;
        this.historicoPrecos = new ArrayList<>();
        this.historicoPrecos.add(precoAtual);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getSigla() {
        return sigla;
    }

    public double getPrecoAtual() {
        return precoAtual;
    }

    public List<Double> getHistoricoPrecos() {
        return historicoPrecos;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public void setPrecoAtual(double precoAtual) {
        this.precoAtual = precoAtual;
        this.historicoPrecos.add(precoAtual); // atualiza também o histórico
    }

    public void setHistoricoPrecos(List<Double> historicoPrecos) {
        this.historicoPrecos = historicoPrecos;
    }

    @Override
    public String toString() {
        return "entity.financeiro.Ativo {" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", sigla='" + sigla + '\'' +
                ", precoAtual=" + precoAtual +
                ", historicoPrecos=" + historicoPrecos +
                '}';
    }
}
