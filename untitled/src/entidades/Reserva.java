package untitled.src.entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Reserva implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private Cliente cliente;
    private Espaco espaco;
    private LocalDate dataReserva;
    private LocalTime horaInicio;
    private LocalTime horaFim;
    private List<ServicoAdicional> servicoAdicionais;
    private double valorTotal;

    public Reserva(int id, Cliente cliente, Espaco espaco, LocalDate dataReserva, LocalTime horaInicio, LocalTime horaFim) {

        this.servicoAdicionais = new ArrayList<>();
        this.id = id;
        this.cliente = cliente;
        this.espaco = espaco;
        this.dataReserva = dataReserva;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
        calcularValorTotal();
    }

    public void addServicoAdicional(ServicoAdicional servicoAdicional){
        this.servicoAdicionais.add(servicoAdicional);
        calcularValorTotal();
    }

    public double calcularValorTotal(){
        java.time.Duration duracao = java.time.Duration.between(horaInicio, horaFim);
        double horasUtilizadas = duracao.toMinutes() / 60.0;

        double valorEspaco = horasUtilizadas * espaco.getValorHora();

        double valorAdicionalTotal = 0;
        for (ServicoAdicional servicoAdicional: this.servicoAdicionais){
            valorAdicionalTotal += servicoAdicional.getValorTotal();
        }

        return this.valorTotal = valorEspaco + valorAdicionalTotal;
    }

    public int getId() {
        return id;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public List<ServicoAdicional> getServicoAdicionais() {
        return servicoAdicionais;
    }

    public LocalTime getHoraFim() {
        return horaFim;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public LocalDate getDataReserva() {
        return dataReserva;
    }

    public Espaco getEspaco() {
        return espaco;
    }

    public Cliente getCliente() {
        return cliente;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatadorHora = DateTimeFormatter.ofPattern("HH:mm");

        StringBuilder sb = new StringBuilder();
        sb.append("Reserva ID: ").append(id).append("\n");
        sb.append("Cliente: ").append(cliente.getNome()).append(" (CPF: ").append(cliente.getCpf()).append(")\n");
        sb.append("Espaço: ").append(espaco.getNome()).append(" - ").append(espaco.getTipo()).append("\n");
        sb.append("Data: ").append(dataReserva.format(formatadorData)).append("\n");
        sb.append("Horário: ").append(horaInicio.format(formatadorHora)).append(" às ").append(horaFim.format(formatadorHora)).append("\n");
        sb.append("Valor Total: R$ ").append(String.format("%.2f", valorTotal)).append("\n");

        if (!servicoAdicionais.isEmpty()) {
            sb.append("Serviços Adicionais:\n");
            for (ServicoAdicional servico : servicoAdicionais) {
                sb.append("  - ").append(servico.getDescricao()).append(" (R$ ").append(String.format("%.2f", servico.getValorTotal())).append(")\n");
            }
        }

        return sb.toString();
    }
}
