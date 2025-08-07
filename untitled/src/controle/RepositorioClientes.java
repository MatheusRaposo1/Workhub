package untitled.src.controle;

import untitled.src.entidades.Cliente;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RepositorioClientes implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Map<String, Cliente> clientes;

    public RepositorioClientes(){
        this.clientes = new HashMap<>();
    }

    public Cliente buscarClientePorCpf(String cpf) {
        return clientes.get(cpf);
    }

    public Cliente cadastrarCliente(Cliente cliente) {
        clientes.put(cliente.getCpf(), cliente);
        return cliente;
    }

    public void deletarCliente(String cpf) {
        clientes.remove(cpf);
    }

    public List<Cliente> buscarClientes() {
        return clientes.values().stream().toList();
    }

    public Map<String, Cliente> getClientes() {
        return clientes;
    }
}
