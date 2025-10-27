package model;

import java.time.LocalDate;
import java.util.List;

public class Emprestimo {
    private Aluno aluno;
    private List<Livro> livros;
    private LocalDate dataEmprestimo, dataDevolucaoPrevista;
    private Funcionario atendente;

    public Emprestimo(Aluno aluno, List<Livro> livros, LocalDate dataEmprestimo, LocalDate dataDevolucaoPrevista, Funcionario atendente) {
        this.aluno = aluno;
        this.livros = livros;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.atendente = atendente;
    }

    public Aluno getAluno() { return aluno; }

    @Override
    public String toString() {
        return "Aluno: " + aluno + ", Livros: " + livros + ", Empréstimo: " + dataEmprestimo + ", Devolução: " + dataDevolucaoPrevista;
    }
}
