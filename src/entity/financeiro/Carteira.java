package entity.financeiro;

import java.util.List;

public class Carteira {
    private int id;
    private double saldoTotal;
    private String estrategia;
    private java.util.List<Ativo> ativos;

    public Carteira() {
        this.ativos = new java.util.ArrayList<>();
    }

    public List<Ativo> getAtivos() {
        return ativos;
    }

    public int getId() {
        return id;
    }

    public void adicionarAtivo(Ativo ativo) {
        ativos.add(ativo);
    }

    public void calcularRisco() {
        System.out.println("Calculando risco da carteira...");
    }

    public void recomendar() {
        System.out.println("Recomendações de investimento geradas.");
    }
}
