// Integrantes:
// Jacielton Jhone Gregorio da Silva
// Eryclison Davidson Pereira da Silva
// Isaac Grabriel de Almeida Gomes
// Christyan Fernando Milanez Lima
// Andre Cleber Pena Silva

import java.util.List;

public interface GerenciadorContatos {
    void adicionarContato(Contato contato) throws ContatoExistenteException;
    Contato buscarContato(String nome) throws ContatoNaoEncontradoException;
    void removerContato(String nome) throws ContatoNaoEncontradoException;
    List<Contato> listarTodosContatos();
}
