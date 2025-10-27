package util;

import model.Emprestimo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class HistoricoEmprestimos {
    private HashMap<String, List<Emprestimo>> emprestimosPorAluno = new HashMap<>();

    public void adicionar(String ra, Emprestimo e) {
        emprestimosPorAluno.computeIfAbsent(ra, k -> new ArrayList<>()).add(e);
    }

    public List<Emprestimo> consultar(String ra) {
        return emprestimosPorAluno.getOrDefault(ra, new ArrayList<>());
    }
}
