package util;

import model.Aluno;
import java.util.LinkedList;
import java.util.Queue;

public class FilaAtendimento {
    private Queue<Aluno> fila = new LinkedList<>();

    public void adicionar(Aluno aluno) { fila.add(aluno); }
    public Aluno atender() { return fila.poll(); }
    public boolean estaVazia() { return fila.isEmpty(); }
}
