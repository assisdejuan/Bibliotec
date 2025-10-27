package util;

import java.util.HashSet;
import java.util.Set;

public class CategoriasLivros {
    private Set<String> categorias = new HashSet<>();

    public void adicionar(String categoria) { categorias.add(categoria); }
    public Set<String> getCategorias() { return categorias; }
}
