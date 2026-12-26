package br.com.ebac.projeto1;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.swing.SwingUtilities;

public class CadastroClientes {
    private final Map<String, Cliente> clientes = new LinkedHashMap<>();

    public boolean cadastrar(Cliente cliente) {
        return clientes.putIfAbsent(cliente.getCpf(), cliente) == null;
    }

    public Optional<Cliente> buscar(String cpf) {
        return Optional.ofNullable(clientes.get(cpf));
    }

    public boolean atualizar(String cpf, String nome, String email) {
        Cliente cliente = clientes.get(cpf);
        if (cliente == null) {
            return false;
        }
        cliente.atualizar(nome, email);
        return true;
    }

    public boolean excluir(String cpf) {
        return clientes.remove(cpf) != null;
    }

    public List<Cliente> listar() {
        return List.copyOf(clientes.values());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaCadastroClientes(new CadastroClientes()).setVisible(true));
    }
}
