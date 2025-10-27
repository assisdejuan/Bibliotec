package model;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String cnpj, nome;
    private Endereco endereco;
    private Funcionario responsavel;
    private List<Livro> livros = new ArrayList<>();

    public Biblioteca(String cnpj, String nome, Endereco endereco, Funcionario responsavel) {
        this.cnpj = cnpj;
        this.nome = nome;
        this.endereco = endereco;
        this.responsavel = responsavel;
    }

    public void adicionarLivro(Livro livro) { livros.add(livro); }

    public List<Livro> getLivros() { return livros; }

    @Override
    public String toString() {
        return nome + " (" + cnpj + "), Responsável: " + responsavel;
    }
}
