package Porjeto.LP.SI.Turismo2026.Lira.Gabriel;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class RepositorioAtrativos implements GerenciadorAtrativos {
    private List<AtrativoTuristico> atrativos = new ArrayList<>();
    private String arquivo;

    public RepositorioAtrativos(String arquivo) {
        this.arquivo = arquivo;
    }

    @Override
    public void cadastrar(AtrativoTuristico a) throws AtrativoException {
        if (atrativos.contains(a)) {
            throw new AtrativoException("Já existe um atrativo com esse nome.");
        }
        atrativos.add(a);
    }

    @Override
    public AtrativoTuristico pesquisar(String nome) throws AtrativoException {
        for (AtrativoTuristico a : atrativos) {
            if (a.getNome().equalsIgnoreCase(nome)) {
                return a;
            }
        }
        throw new AtrativoException("Atrativo não encontrado.");
    }

    @Override
    public void remover(String nome) throws AtrativoException {
        AtrativoTuristico a = pesquisar(nome);
        atrativos.remove(a);
    }

    @Override
    public List<AtrativoTuristico> listarTodos() {
        return atrativos;
    }


    @Override
    public void carregar() throws IOException {
        File f = new File(arquivo);
        if (!f.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f, StandardCharsets.UTF_8))) {
            String linha = br.readLine();
            while (linha != null) {
                String[] partes = linha.split(";", 3);
                if (partes.length == 3) {
                    atrativos.add(new AtrativoTuristico(partes[0], partes[1], partes[2]));
                }
                linha = br.readLine();
            }
        }
    }

    @Override
    public void salvar() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo, StandardCharsets.UTF_8))) {
            for (AtrativoTuristico a : atrativos) {
                bw.write(a.getNome() + ";" + a.getCategoria() + ";" + a.getDescricao());
                bw.newLine();
            }
        }
    }
}
