package model;

public class Livro {
    private String titulo, autor, isbn, categoria;
    private int anoPublicacao, exemplaresDisponiveis;
    private Editora editora;

    public Livro(String titulo, String autor, int anoPublicacao, String isbn, String categoria, int exemplaresDisponiveis, Editora editora) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.isbn = isbn;
        this.categoria = categoria;
        this.exemplaresDisponiveis = exemplaresDisponiveis;
        this.editora = editora;
    }

    public boolean emprestar() {
        if (exemplaresDisponiveis > 0) {
            exemplaresDisponiveis--;
            return true;
        }
        return false;
    }

    public void devolver() { exemplaresDisponiveis++; }

    public String getCategoria() { return categoria; }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (" + anoPublicacao + ")";
    }
}
