package untitled.src.fronteira;

import untitled.src.controle.AdministradorSistema;
import untitled.src.entidades.Reserva;
import untitled.src.excecoes.*;

import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MenuReservas {

    private final AdministradorSistema administradorSistema;

    public MenuReservas(AdministradorSistema administradorSistema){
        this.administradorSistema = administradorSistema;
    }

    private void exibirMenu(){
        System.out.println("=== MENU DE RESERVAS ===");
        System.out.println("Escolha uma opcao:");
        System.out.println("Opcao 1: Cadastrar reserva");
        System.out.println("Opcao 2: Deletar reserva");
        System.out.println("Opcao 3: Buscar reserva");
        System.out.println("Opcao 4: Listar reservas");
        System.out.println("Opcao 5: Adicionar servico a reserva");
        System.out.println("Opcao 6: Voltar ao menu principal");
    }

    private void cadastrarReserva(Scanner scan){
        try {
            System.out.println("Digite o ID da reserva: ");
            Integer id = scan.nextInt();
            scan.nextLine();
            System.out.println("Digite o ID do espaco: ");
            Integer idEspaco = scan.nextInt();
            scan.nextLine();
            System.out.println("Digite o cpf do cliente: ");
            String cpf = scan.nextLine();
            System.out.println("Digite a data da reserva (dd/MM/yyyy):");
            String data = scan.nextLine();
            System.out.println("Diga a hora que deseja reservar (HH:mm): ");
            String horaInicio = scan.nextLine();
            System.out.println("Diga a hora que deseja encerrar (HH:mm): ");
            String horaFim = scan.nextLine();

            administradorSistema.cadastrarReserva(id, idEspaco, cpf, data, horaInicio, horaFim);
            System.out.println("Reserva cadastrada com sucesso!");

        } catch (ClienteNaoEncontradoException | EspacoIndisponivelException e) {
            System.err.println("Erro: " + e.getMessage());
        } catch (DateTimeParseException e) {
            System.err.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    private void deletarReserva(Scanner scan){
        try {
            System.out.println("Digite o Id da reserva:");
            Integer id = scan.nextInt();
            administradorSistema.deletarReserva(id);
            System.out.println("Reserva deletada com sucesso!");
        } catch (ReservaNaoEncontradaException e) {
            System.err.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    private void buscarReserva(Scanner scan){
        try {
            System.out.println("Digite o Id da reserva:");
            Integer id = scan.nextInt();
            Reserva reserva = administradorSistema.buscarReservaPorId(id);
            System.out.println("Reserva encontrada:");
            System.out.println(reserva);
        } catch (ReservaNaoEncontradaException e) {
            System.err.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    private void listarReservas(Scanner scan){
        try {
            List<Reserva> reservas = administradorSistema.buscarReservas();
            if (reservas.isEmpty()) {
                System.out.println("Nenhuma reserva encontrada.");
            } else {
                System.out.println("=== LISTA DE RESERVAS ===");
                reservas.forEach(System.out::println);
            }
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    private void servicoAdicional(){
        System.out.println("=== SERVIÇOS ADICIONAIS ===");
        System.out.println("Opção 1: Café Premium");
        System.out.println("Opção 2: Locker");
        System.out.println("Opção 3: Recebimento de correspondência");
        System.out.println("Opção 4: Estacionamento");
        System.out.println("Escolha uma opção:");
    }

    private void adicionarServicosAReserva(Scanner scan){
        try {
            System.out.println("Qual o ID da reserva?");
            Integer id = scan.nextInt();
            scan.nextLine();

            servicoAdicional();
            int numero = scan.nextInt();
            scan.nextLine();

            String servico;
            switch (numero){
                case 1 -> servico = "Café Premium";
                case 2 -> servico = "Locker";
                case 3 -> servico = "Recebimento de correspondencia";
                case 4 -> servico = "Estacionamento";
                default -> {
                    System.out.println("Opção inválida");
                    return;
                }
            }

            administradorSistema.adicionarServicoAdicional(id, servico);
            System.out.println("Serviço adicionado com sucesso!");

        } catch (ReservaNaoEncontradaException | ServicoInvalidoException e) {
            System.err.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }



    public void execute(Scanner scan){

        int x = 0;
        while(x!=1){
            int numero;
            exibirMenu();
            numero = scan.nextInt();
            scan.nextLine();
            switch(numero){
                case 1:
                    cadastrarReserva(scan);
                    break;

                case 2:
                    deletarReserva(scan);
                    break;

                case 3:
                    buscarReserva(scan);
                    break;
                case 4:
                    listarReservas(scan);
                    break;
                case 5:
                    adicionarServicosAReserva(scan);
                    break;
                case 6:
                    x = 1;
                    break;
                default:
                    System.out.println("Opcão inválida!!!");
                    break;
            }
        }


    }

}
