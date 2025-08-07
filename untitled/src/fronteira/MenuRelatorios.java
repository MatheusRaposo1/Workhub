package untitled.src.fronteira;

import untitled.src.controle.AdministradorSistema;
import untitled.src.entidades.Reserva;
import untitled.src.entidades.Espaco;
import untitled.src.entidades.ServicoAdicional;
import untitled.src.excecoes.*;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class MenuRelatorios {

    private final AdministradorSistema administradorSistema;

    public MenuRelatorios(AdministradorSistema administradorSistema) {
        this.administradorSistema = administradorSistema;
    }

    private void exibirMenu() {
        System.out.println("=== MENU DE RELATÓRIOS ===");
        System.out.println("Escolha uma opção:");
        System.out.println("Opção 1: Reservas por Cliente");
        System.out.println("Opção 2: Utilização de Espaços");
        System.out.println("Opção 3: Faturamento");
        System.out.println("Opção 4: Serviços Adicionais");
        System.out.println("Opção 5: Voltar ao menu principal");
    }

    private void relatorioReservasPorCliente(Scanner scan) {
        try {
            System.out.println("Digite o CPF do cliente:");
            String cpf = scan.nextLine();

            List<Reserva> reservas = administradorSistema.buscarReservasPorCliente(cpf);

            System.out.println("\n=== RELATÓRIO DE RESERVAS POR CLIENTE ===");
            System.out.println("CPF: " + cpf);

            if (reservas.isEmpty()) {
                System.out.println("Nenhuma reserva encontrada para este cliente.");
            } else {
                System.out.println("Total de reservas: " + reservas.size());
                System.out.println("\nDetalhes das reservas:");
                reservas.forEach(reserva -> {
                    System.out.println("- ID: " + reserva.getId() +
                                     " | Espaço: " + reserva.getEspaco().getNome() +
                                     " | Data: " + reserva.getDataReserva() +
                                     " | Valor: R$ " + String.format("%.2f", reserva.getValorTotal()));
                });

                double totalFaturamento = administradorSistema.calcularFaturamentoPorCliente(cpf);
                System.out.println("\nFaturamento total do cliente: R$ " + String.format("%.2f", totalFaturamento));
            }

        } catch (ClienteNaoEncontradoException e) {
            System.err.println("Erro: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    private void relatorioUtilizacaoEspacos() {
        try {
            List<Espaco> espacos = administradorSistema.buscarEspacos();
            List<Reserva> todasReservas = administradorSistema.buscarReservas();

            System.out.println("\n=== RELATÓRIO DE UTILIZAÇÃO DE ESPAÇOS ===");

            if (espacos.isEmpty()) {
                System.out.println("Nenhum espaço cadastrado.");
                return;
            }

            for (Espaco espaco : espacos) {
                long numReservas = todasReservas.stream()
                    .filter(reserva -> reserva.getEspaco().getId() == espaco.getId())
                    .count();

                long horasTotais = todasReservas.stream()
                    .filter(reserva -> reserva.getEspaco().getId() == espaco.getId())
                    .mapToLong(reserva ->
                        java.time.Duration.between(reserva.getHoraInicio(), reserva.getHoraFim()).toHours())
                    .sum();

                double faturamento = administradorSistema.calcularFaturamentoPorEspaco(espaco.getId());

                System.out.println("Espaço: " + espaco.getNome() + " (ID: " + espaco.getId() + ")");
                System.out.println("  - Tipo: " + espaco.getTipo());
                System.out.println("  - Número de reservas: " + numReservas);
                System.out.println("  - Horas totais utilizadas: " + horasTotais);
                System.out.println("  - Faturamento: R$ " + String.format("%.2f", faturamento));
                System.out.println();
            }

        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    private void relatorioFaturamento() {
        try {
            double faturamentoTotal = administradorSistema.calcularFaturamentoTotal();
            List<Reserva> todasReservas = administradorSistema.buscarReservas();

            System.out.println("\n=== RELATÓRIO DE FATURAMENTO ===");
            System.out.println("Faturamento total: R$ " + String.format("%.2f", faturamentoTotal));
            System.out.println("Total de reservas: " + todasReservas.size());

            if (!todasReservas.isEmpty()) {
                double ticketMedio = faturamentoTotal / todasReservas.size();
                System.out.println("Ticket médio por reserva: R$ " + String.format("%.2f", ticketMedio));

                // Faturamento por espaço
                System.out.println("\nFaturamento por espaço:");
                Map<String, Double> faturamentoPorEspaco = todasReservas.stream()
                    .collect(Collectors.groupingBy(
                        reserva -> reserva.getEspaco().getNome(),
                        Collectors.summingDouble(Reserva::getValorTotal)
                    ));

                faturamentoPorEspaco.forEach((nomeEspaco, valor) ->
                    System.out.println("  - " + nomeEspaco + ": R$ " + String.format("%.2f", valor))
                );
            }

        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
        }
    }

    private void relatorioServicosAdicionais() {
        try {
            List<Reserva> todasReservas = administradorSistema.buscarReservas();

            System.out.println("\n=== RELATÓRIO DE SERVIÇOS ADICIONAIS ===");

            Map<String, Long> quantidadePorServico = todasReservas.stream()
                .flatMap(reserva -> reserva.getServicoAdicionais().stream())
                .collect(Collectors.groupingBy(
                    ServicoAdicional::getDescricao,
                    Collectors.counting()
                ));

            Map<String, Double> faturamentoPorServico = todasReservas.stream()
                .flatMap(reserva -> reserva.getServicoAdicionais().stream())
                .collect(Collectors.groupingBy(
                    ServicoAdicional::getDescricao,
                    Collectors.summingDouble(ServicoAdicional::getValorTotal)
                ));

            if (quantidadePorServico.isEmpty()) {
                System.out.println("Nenhum serviço adicional foi contratado.");
            } else {
                System.out.println("Serviços contratados:");
                quantidadePorServico.forEach((descricao, quantidade) -> {
                    double faturamento = faturamentoPorServico.getOrDefault(descricao, 0.0);
                    System.out.println("  - " + descricao + ":");
                    System.out.println("    Quantidade: " + quantidade);
                    System.out.println("    Faturamento: R$ " + String.format("%.2f", faturamento));
                });

                double faturamentoTotalServicos = faturamentoPorServico.values().stream()
                    .mapToDouble(Double::doubleValue).sum();
                System.out.println("\nFaturamento total com serviços: R$ " +
                                 String.format("%.2f", faturamentoTotalServicos));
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
                    relatorioReservasPorCliente(scan);
                    break;
                case 2:
                    relatorioUtilizacaoEspacos();
                    break;
                case 3:
                    relatorioFaturamento();
                    break;
                case 4:
                    relatorioServicosAdicionais();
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
