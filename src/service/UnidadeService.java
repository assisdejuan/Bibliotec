package service;

import model.UnidadeBiblioteca;
import java.util.ArrayList;
import java.util.List;

public class UnidadeService {
    private List<UnidadeBiblioteca> unidades = new ArrayList<>();

    public void cadastrarUnidade(UnidadeBiblioteca unidade) { unidades.add(unidade); }
    public List<UnidadeBiblioteca> listarUnidades() { return unidades; }
}
