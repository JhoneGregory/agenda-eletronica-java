// Integrantes:
// Jacielton Jhone Gregorio da Silva
// Eryclison Davidson Pereira da Silva
// Isaac Grabriel de Almeida Gomes
// Christyan Fernando Milanez Lima
// Andre Cleber Pena Silva

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class AgendaManager implements GerenciadorContatos {
    // Usamos HashMap com chave sendo o nome em lowercase para buscas simples por nome
    private final Map<String, Contato> contatos;

    public AgendaManager() {
        this.contatos = new HashMap<>();
    }

    private String chave(String nome) {
        return nome == null ? "" : nome.trim().toLowerCase();
    }

    @Override
    public void adicionarContato(Contato contato) throws ContatoExistenteException {
        String chave = chave(contato.getNome());
        if (chave.isEmpty()) {
            throw new IllegalArgumentException("Nome do contato não pode ser vazio.");
        }
        if (contatos.containsKey(chave)) {
            throw new ContatoExistenteException("Contato com o nome '" + contato.getNome() + "' já existe.");
        }
        contatos.put(chave, contato);
    }

    @Override
    public Contato buscarContato(String nome) throws ContatoNaoEncontradoException {
        String chave = chave(nome);
        Contato c = contatos.get(chave);
        if (c == null) {
            throw new ContatoNaoEncontradoException("Contato '" + nome + "' não encontrado.");
        }
        return c;
    }

    @Override
    public void removerContato(String nome) throws ContatoNaoEncontradoException {
        String chave = chave(nome);
        if (!contatos.containsKey(chave)) {
            throw new ContatoNaoEncontradoException("Contato '" + nome + "' não encontrado.");
        }
        contatos.remove(chave);
    }

    @Override
    public List<Contato> listarTodosContatos() {
        return new ArrayList<>(contatos.values());
    }

    // Requisito: retorna contatos ordenados alfabeticamente por nome
    public List<Contato> listarContatosOrdenados() {
        return contatos.values()
                .stream()
                .sorted(Comparator.comparing(c -> c.getNome().toLowerCase()))
                .collect(Collectors.toList());
    }

    // Requisito: buscar contatos por domínio do email
    public List<Contato> buscarPorDominioEmail(String dominio) {
        if (dominio == null) dominio = "";
        final String domLower = dominio.toLowerCase().trim();
        return contatos.values()
                .stream()
                .filter(c -> {
                    String email = c.getEmail();
                    if (email == null) return false;
                    int at = email.lastIndexOf('@');
                    if (at == -1) return false;
                    String d = email.substring(at + 1).toLowerCase();
                    return d.equals(domLower) || d.endsWith("." + domLower);
                })
                .sorted(Comparator.comparing(c -> c.getNome().toLowerCase()))
                .collect(Collectors.toList());
    }

    // Salva em CSV: formato nome;telefone;email (um por linha)
    public void salvarContatosCSV(String nomeArquivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeArquivo))) {
            for (Contato c : listarContatosOrdenados()) {
                // escape simples: substituir ; por ,
                String nome = c.getNome().replace(";", ",");
                String tel = c.getTelefone().replace(";", ",");
                String email = c.getEmail().replace(";", ",");
                bw.write(nome + ";" + tel + ";" + email);
                bw.newLine();
            }
        }
    }

    // Carrega CSV: cada linha nome;telefone;email
    public void carregarContatosCSV(String nomeArquivo) throws IOException {
        File f = new File(nomeArquivo);
        if (!f.exists()) {
            throw new FileNotFoundException("Arquivo não encontrado: " + nomeArquivo);
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linha;
            int linhaNum = 0;
            while ((linha = br.readLine()) != null) {
                linhaNum++;
                if (linha.trim().isEmpty()) continue;
                String[] partes = linha.split(";", -1);
                if (partes.length < 3) {
                    // Linha inválida: ignorar ou poderia lançar exceção - aqui optamos por pular
                    System.err.println("Aviso: linha " + linhaNum + " com formato inválido, ignorada.");
                    continue;
                }
                String nome = partes[0].trim();
                String telefone = partes[1].trim();
                String email = partes[2].trim();
                Contato c = new Contato(nome, telefone, email);
                try {
                    adicionarContato(c);
                } catch (ContatoExistenteException e) {
                    // Se já existe, apenas atualizar o registro existente (opcional) ou ignorar.
                    // Aqui escolhemos atualizar telefone e email do contato existente.
                    Contato existente = contatos.get(chave(nome));
                    if (existente != null) {
                        existente.setTelefone(telefone);
                        existente.setEmail(email);
                    }
                }
            }
        }
    }
}
