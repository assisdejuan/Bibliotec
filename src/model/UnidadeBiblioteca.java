package model;

public class UnidadeBiblioteca {
    private String cnpj, nome;
    private Endereco endereco;
    private Funcionario responsavel;

    public UnidadeBiblioteca(String cnpj, String nome, Endereco endereco, Funcionario responsavel) {
        this.cnpj = cnpj;
        this.nome = nome;
        this.endereco = endereco;
        this.responsavel = responsavel;
    }

    @Override
    public String toString() {
        return nome + " (" + cnpj + "), Responsável: " + responsavel + ", Endereço: " + endereco;
    }
}
