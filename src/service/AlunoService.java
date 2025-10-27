package service;

import model.Aluno;
import java.util.ArrayList;
import java.util.List;

public class AlunoService {
    private List<Aluno> alunos = new ArrayList<>();

    public void cadastrarAluno(Aluno aluno) { alunos.add(aluno); }
    public List<Aluno> listarAlunos() { return alunos; }
}
