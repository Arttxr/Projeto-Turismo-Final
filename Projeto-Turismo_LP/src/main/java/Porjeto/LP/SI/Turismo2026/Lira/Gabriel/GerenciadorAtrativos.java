package Porjeto.LP.SI.Turismo2026.Lira.Gabriel;

import java.io.IOException;
import java.util.List;


public interface GerenciadorAtrativos {
    void cadastrar(AtrativoTuristico a) throws AtrativoException;
    AtrativoTuristico pesquisar(String nome) throws AtrativoException;
    void remover(String nome) throws AtrativoException;
    List<AtrativoTuristico> listarTodos();
    void carregar() throws IOException;
    void salvar() throws IOException;
}
