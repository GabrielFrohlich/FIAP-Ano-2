package entity.financeiro;

import java.util.Date;

class Transacao {
    private int id;
    private java.util.Date data;
    private String tipo;
    private double valor;

    public Transacao(int id, java.util.Date data, String tipo, double valor) {
        this.id = id;
        this.data = data;
        this.tipo = tipo;
        this.valor = valor;
    }

    public void registrar() {
        System.out.println("Transação registrada: " + tipo + " no valor de " + valor);
    }

    public int getId() {
        return id;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
