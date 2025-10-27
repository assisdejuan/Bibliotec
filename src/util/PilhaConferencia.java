package util;

import model.Livro;
import java.util.Stack;

public class PilhaConferencia {
    private Stack<Livro> pilha = new Stack<>();

    public void adicionar(Livro livro) { pilha.push(livro); }
    public Livro inspecionar() { return pilha.pop(); }
    public boolean estaVazia() { return pilha.isEmpty(); }
}
