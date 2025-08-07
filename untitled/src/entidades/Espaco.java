package untitled.src.entidades;

import java.io.Serializable;

public abstract class Espaco implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nome;
    private double valorHora;
    private boolean disponivel;

    public Espaco(int id, double valorHora, String nome) {
        this.id = id;
        this.disponivel = true;
        this.valorHora = valorHora;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getValorHora() {
        return valorHora;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public abstract String getTipo();
    public  abstract String getDescricaoCompleta();

    public void reservar() {
        this.disponivel = false;
    }
}
