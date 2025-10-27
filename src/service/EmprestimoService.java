package service;

import model.*;
import util.HistoricoEmprestimos;
import util.PilhaConferencia;

import java.time.LocalDate;
import java.util.List;

public class EmprestimoService {
    private HistoricoEmprestimos historico;
    private PilhaConferencia pilha;

    public EmprestimoService(HistoricoEmprestimos historico, PilhaConferencia pilha) {
        this.historico = historico;
        this.pilha = pilha;
    }

    public boolean realizarEmprestimo(Aluno aluno, List<Livro> livros, Funcionario atendente) {
        boolean disponiveis = true;
        for (Livro l : livros) if (!l.emprestar()) disponiveis = false;
        if (!disponiveis) return false;

        Emprestimo e = new Emprestimo(aluno, livros, LocalDate.now(), LocalDate.now().plusDays(7), atendente);
        historico.adicionar(aluno.getRa(), e);
        return true;
    }

    public void devolverLivros(List<Livro> livros) {
        for (Livro l : livros) pilha.adicionar(l);
    }

    public boolean renovarEmprestimo(Emprestimo emprestimo, int diasAtuais, int limitePadrao, Supervisor supervisor) {
        if (diasAtuais <= limitePadrao) {
            return true;
        } else {
            return supervisor.autorizarRenovacao(diasAtuais, limitePadrao);
        }
    }
}
