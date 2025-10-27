package model;

public class Aluno {
    private String ra, nome, curso, telefone, email;
    private Endereco endereco;

    public Aluno(String ra, String nome, String curso, String telefone, String email, Endereco endereco) {
        this.ra = ra;
        this.nome = nome;
        this.curso = curso;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }

    public String getRa() { return ra; }

    @Override
    public String toString() {
        return "RA: " + ra + ", Nome: " + nome + ", Curso: " + curso + ", Email: " + email + ", Endereço: " + endereco;
    }
}
