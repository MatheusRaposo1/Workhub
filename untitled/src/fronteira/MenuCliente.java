package untitled.src.fronteira;

import untitled.src.controle.AdministradorSistema;
import untitled.src.entidades.Cliente;
import untitled.src.excecoes.*;

import java.util.List;
import java.util.Scanner;

public class MenuCliente {

    private final AdministradorSistema administradorSistema;

    public MenuCliente(AdministradorSistema administradorSistema) {
        this.administradorSistema = administradorSistema;
    }

    private void exibirMenu() {
        System.out.println("=== MENU DE CLIENTES ===");
        System.out.println("Escolha uma opção:");
        System.out.println("Opção 1: Cadastrar cliente");
        System.out.println("Opção 2: Deletar cliente");
        System.out.println("Opção 3: Buscar cliente");
        System.out.println("Opção 4: Listar clientes");
        System.out.println("Opção 5: Voltar ao menu principal");
    }

    private void cadastrarCliente(Scanner scan) {
        try {
            System.out.println("Digite o CPF do cliente:");
            String cpf = scan.nextLine();
            System.out.println("Digite o nome do cliente:");
            String nome = scan.nextLine();
            System.out.println("Digite o email do cliente:");
            String email = scan.nextLine();
            System.out.println("Digite o telefone do cliente:");
            String telefone = scan.nextLine();

            Cliente cliente = administradorSistema.cadastrarCliente(cpf, nome, email, telefone);
            System.out.println("Cliente cadastrado com sucesso!");
            System.out.println(cliente);

        } catch (ClienteJaCadastradoException e) {
            System.err.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    private void deletarCliente(Scanner scan) {
        try {
            System.out.println("Digite o CPF do cliente a ser deletado:");
            String cpf = scan.nextLine();

            administradorSistema.deletarCliente(cpf);
            System.out.println("Cliente deletado com sucesso!");

        } catch (ClienteNaoEncontradoException e) {
            System.err.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    private void buscarCliente(Scanner scan) {
        try {
            System.out.println("Digite o CPF do cliente:");
            String cpf = scan.nextLine();

            Cliente cliente = administradorSistema.buscarClientePorCpf(cpf);
            System.out.println("Cliente encontrado:");
            System.out.println(cliente);

        } catch (ClienteNaoEncontradoException e) {
            System.err.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    private void listarClientes() {
        try {
            List<Cliente> clientes = administradorSistema.buscarClientes();
            if (clientes.isEmpty()) {
                System.out.println("Nenhum cliente cadastrado.");
            } else {
                System.out.println("=== LISTA DE CLIENTES ===");
                clientes.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    public void execute(Scanner scan) {
        int x = 0;
        while (x != 1) {
            exibirMenu();
            int numero = scan.nextInt();
            scan.nextLine();

            switch (numero) {
                case 1:
                    cadastrarCliente(scan);
                    break;
                case 2:
                    deletarCliente(scan);
                    break;
                case 3:
                    buscarCliente(scan);
                    break;
                case 4:
                    listarClientes();
                    break;
                case 5:
                    x = 1;
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
    }
}
