package model;

public class Supervisor {
    private String nome;

    public Supervisor(String nome) { this.nome = nome; }

    public boolean autorizarRenovacao(int diasAtuais, int limitePadrao) {

        return diasAtuais > limitePadrao;
    }

    @Override
    public String toString() { return nome; }
}
