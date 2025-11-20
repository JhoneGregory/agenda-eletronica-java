// Integrantes:
// Jacielton Jhone Gregorio da Silva
// Eryclison Davidson Pereira da Silva
// Isaac Grabriel de Almeida Gomes
// Christyan Fernando Milanez Lima
// Andre Cleber Pena Silva

public class Contato {
    private String nome;
    private String telefone;
    private String email;

    public Contato(String nome, String telefone, String email) {
        this.nome = nome != null ? nome.trim() : "";
        this.telefone = telefone != null ? telefone.trim() : "";
        this.email = email != null ? email.trim() : "";
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome != null ? nome.trim() : "";
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone != null ? telefone.trim() : "";
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email != null ? email.trim() : "";
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Telefone: " + telefone + " | Email: " + email;
    }
}
