import model.*;
import service.*;
import util.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        AlunoService alunoService = new AlunoService();
        LivroService livroService = new LivroService();
        HistoricoEmprestimos historico = new HistoricoEmprestimos();
        PilhaConferencia pilha = new PilhaConferencia();
        EmprestimoService emprestimoService = new EmprestimoService(historico, pilha);
        FilaAtendimento fila = new FilaAtendimento();
        CategoriasLivros categorias = new CategoriasLivros();
        UnidadeService unidadeService = new UnidadeService();
        Supervisor supervisor = new Supervisor("Carlos");

        Endereco end = new Endereco("Rua A", "123", "Cidade X", "SP", "12345-678");
        Aluno aluno = new Aluno("RA123", "João Silva", "Engenharia", "99999-0000", "joao@uni.edu", end);
        alunoService.cadastrarAluno(aluno);

        Funcionario atendente = new Funcionario("Maria");

        Editora editora = new Editora("Editora Alfa");
        Livro livro1 = new Livro("Java Básico", "Autor A", 2020, "1111", "Programação", 5, editora);
        Livro livro2 = new Livro("Algoritmos", "Autor B", 2019, "2222", "Programação", 3, editora);
        livroService.cadastrarLivro(livro1);
        livroService.cadastrarLivro(livro2);
        categorias.adicionar(livro1.getCategoria());
        categorias.adicionar(livro2.getCategoria());

        UnidadeBiblioteca unidade = new UnidadeBiblioteca("12.345.678/0001-90", "Biblioteca Central", end, atendente);
        unidadeService.cadastrarUnidade(unidade);

        fila.adicionar(aluno);

        List<Livro> livrosParaEmprestimo = new ArrayList<>();
        livrosParaEmprestimo.add(livro1);
        livrosParaEmprestimo.add(livro2);
        emprestimoService.realizarEmprestimo(aluno, livrosParaEmprestimo, atendente);

        emprestimoService.devolverLivros(livrosParaEmprestimo);

        while (!pilha.estaVazia()) System.out.println("Inspecionado: " + pilha.inspecionar());

        System.out.println("Histórico do aluno RA123: " + historico.consultar("RA123"));

        System.out.println("Categorias únicas: " + categorias.getCategorias());

        Emprestimo ultimo = historico.consultar("RA123").get(0);
        boolean renovado = emprestimoService.renovarEmprestimo(ultimo, 15, 7, supervisor);
        System.out.println("Renovação especial autorizada pelo supervisor? " + renovado);


        System.out.println("Unidades cadastradas: " + unidadeService.listarUnidades());
    }
}
