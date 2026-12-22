package service;
import model.Livro;
import repository.LivroRepository;


import java.util.List;

public class LivroService {
    private LivroRepository repository = new LivroRepository();
    public void cadastrar(Livro livro) {
        if( livro == null ) {
            throw new IllegalArgumentException("Livro inválido!");
        }
        if (repository.buscarPorCodigo(livro.getCodigo()) != null) {
            throw new IllegalArgumentException("Já existe um livro com este código!");
        }
        repository.salvar(livro);
    }

    public List<Livro> listar() {
        return repository.listarTodos();
    }

    public Livro buscarPorCodigo(int codigo) {
        return repository.buscarPorCodigo(codigo);
    }
}
