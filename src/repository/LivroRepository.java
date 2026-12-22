package repository;
import java.util.ArrayList;
import java.util.List;
import model.Livro;


public class LivroRepository {
    private List<Livro> livros = new ArrayList<>();

    public void salvar(Livro livro) {
        livros.add(livro);
    }

    public Livro buscarPorCodigo(int codigo) {
        for(Livro livro : livros) {
            if(livro.getCodigo() == codigo) {
                return livro;
            }
        }
        return null;
    }

    public List<Livro> listarTodos() {
        return  new ArrayList<>(livros);
    }
}
