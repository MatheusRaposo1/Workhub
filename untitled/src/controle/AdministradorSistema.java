package untitled.src.controle;

import untitled.src.entidades.*;
import untitled.src.excecoes.*;
import untitled.src.persistencia.GerenciadorPersistencia;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class AdministradorSistema {

    private final RepositorioClientes repositorioClientes = new RepositorioClientes();
    private final RepositorioEspacos repositorioEspacos = new RepositorioEspacos();
    private final RepositorioReservas repositorioReservas = new RepositorioReservas();

    public AdministradorSistema() {
        try {
            carregarDados();
        } catch (FalhaPersistenciaException e) {
            System.err.println("Aviso: " + e.getMessage());
            System.out.println("Sistema iniciado com repositórios vazios.");
        }
    }


    public void salvarDados() throws FalhaPersistenciaException {
        GerenciadorPersistencia.salvarDados(repositorioClientes, repositorioEspacos, repositorioReservas);
    }

    public void carregarDados() throws FalhaPersistenciaException {
        GerenciadorPersistencia.carregarDados(repositorioClientes, repositorioEspacos, repositorioReservas);
    }

    public Cliente buscarClientePorCpf(String cpf) throws ClienteNaoEncontradoException {
        Cliente cliente = repositorioClientes.buscarClientePorCpf(cpf);
        if (cliente == null) {
            throw new ClienteNaoEncontradoException(cpf);
        }
        return cliente;
    }

    public Cliente cadastrarCliente(String cpf, String nome, String email, String telefone) throws ClienteJaCadastradoException {
        if (repositorioClientes.buscarClientePorCpf(cpf) != null) {
            throw new ClienteJaCadastradoException(cpf);
        }
        Cliente cliente = new Cliente(nome, cpf, email, telefone);
        return repositorioClientes.cadastrarCliente(cliente);
    }

    public void deletarCliente(String cpf) throws ClienteNaoEncontradoException {
        Cliente cliente = repositorioClientes.buscarClientePorCpf(cpf);
        if (cliente == null) {
            throw new ClienteNaoEncontradoException(cpf);
        }
        repositorioClientes.deletarCliente(cpf);
    }

    public List<Cliente> buscarClientes() {
        return repositorioClientes.buscarClientes();
    }

    public void cadastrarEspaco(Integer id, String nome, Double valorHora, String tipo, String descricao ) {
        switch (tipo){
            case "Sala de reunião" -> {
                SalaDeReuniao salaDeReuniao = new SalaDeReuniao(id,valorHora,nome,tipo,descricao);
                repositorioEspacos.cadastrarEspaco(salaDeReuniao);
            }
            case "Sala Privada" -> {
                SalaPrivada salaPrivada = new SalaPrivada(id,valorHora,nome,tipo,descricao);
                repositorioEspacos.cadastrarEspaco(salaPrivada);
            }
            case "Estacão de trabalho" -> {
                EstacaoDeTrabalho estacaoDeTrabalho = new EstacaoDeTrabalho(id,valorHora,nome,tipo,descricao);
                repositorioEspacos.cadastrarEspaco(estacaoDeTrabalho);
            }
            case "Auditorio" -> {
                Auditorio auditorio = new Auditorio(id,valorHora,nome,tipo,descricao);
                repositorioEspacos.cadastrarEspaco(auditorio);
            }
        }
    }

    public Espaco buscarEspaco(Integer id){

        return repositorioEspacos.buscarEspaco(id);

    }


    public void deletarEspaco(Integer id) {

        Espaco espaco = buscarEspaco(id);
        if(espaco==null){
            return;
        }

        repositorioEspacos.deletarEspaco(id);
    }

    public List<Espaco> buscarEspacos() {
        return repositorioEspacos.buscarEspacos();
    }

    public List<Reserva> buscarReservaPorEspaco(Espaco espaco){
        return repositorioReservas.buscarReservaPorEspaco(espaco.getId());
    }

    private boolean verificaReserva(Espaco espaco, LocalDate data, LocalTime horaIni, LocalTime horaFim){

        if (!espaco.isDisponivel()){
            return false;
        }

        List<Reserva> reservas = buscarReservaPorEspaco(espaco);

        for (Reserva reserva : reservas){
            if (reserva.getDataReserva().isEqual(data)) {

                LocalTime reservaInicio = reserva.getHoraInicio();
                LocalTime reservaFim = reserva.getHoraFim();

                if ((horaIni.isBefore(reservaFim) && horaFim.isAfter(reservaInicio))) {
                    return false;
                }
            }
        }
        return true;
    }

    public void cadastrarReserva(Integer id, Integer idEspaco, String cpf, String data, String horaInicio, String horaFim)
            throws ClienteNaoEncontradoException, EspacoIndisponivelException, DateTimeParseException {

        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatadorHora = DateTimeFormatter.ofPattern("HH:mm");

        try {
            LocalDate dataReserva = LocalDate.parse(data, formatador);
            LocalTime horaIni = LocalTime.parse(horaInicio, formatadorHora);
            LocalTime horaFinal = LocalTime.parse(horaFim, formatadorHora);

            Espaco espaco = repositorioEspacos.buscarEspaco(idEspaco);
            if (espaco == null) {
                throw new EspacoIndisponivelException("Espaço com ID " + idEspaco + " não encontrado.");
            }

            Cliente cliente = buscarClientePorCpf(cpf);

            if (!verificaReserva(espaco, dataReserva, horaIni, horaFinal)) {
                throw new EspacoIndisponivelException(idEspaco, data, horaInicio + "-" + horaFim);
            }

            Reserva reserva = new Reserva(id, cliente, espaco, dataReserva, horaIni, horaFinal);
            repositorioReservas.cadastrarReserva(reserva);

        } catch (DateTimeParseException e) {
            throw new DateTimeParseException("Formato de data/hora inválido. Use dd/MM/yyyy para data e HH:mm para hora.", e.getParsedString(), e.getErrorIndex());
        }
    }

    public Reserva buscarReservaPorId(Integer id) throws ReservaNaoEncontradaException {
        Reserva reserva = repositorioReservas.buscarReservaPorId(id);
        if (reserva == null) {
            throw new ReservaNaoEncontradaException(id);
        }
        return reserva;
    }

    public void deletarReserva(Integer id) throws ReservaNaoEncontradaException {
        Reserva reserva = repositorioReservas.buscarReservaPorId(id);
        if (reserva == null) {
            throw new ReservaNaoEncontradaException(id);
        }
        repositorioReservas.deletarReserva(id);
    }

    public void adicionarServicoAdicional(Integer idReserva, String servico)
            throws ReservaNaoEncontradaException, ServicoInvalidoException {

        Reserva reserva = buscarReservaPorId(idReserva);

        ServicoAdicional servicoObj;
        switch (servico.toLowerCase()) {
            case "café premium", "cafe premium" -> servicoObj = new CafePremium();
            case "locker", "loker" -> servicoObj = new Locker();
            case "recebimento de correspondencia", "correspondencia" -> servicoObj = new RecebimentoDeCorrespondencia();
            case "estacionamento" -> servicoObj = new Estacionamento();
            default -> throw new ServicoInvalidoException(servico);
        }

        reserva.addServicoAdicional(servicoObj);
        repositorioReservas.atualizarReserva(reserva);
    }

    public List<Reserva> buscarReservas() {
        return repositorioReservas.buscarReservas();
    }

    // Métodos para relatórios
    public List<Reserva> buscarReservasPorCliente(String cpf) throws ClienteNaoEncontradoException {
        buscarClientePorCpf(cpf);
        return repositorioReservas.buscarReservas().stream()
                .filter(reserva -> reserva.getCliente().getCpf().equals(cpf))
                .toList();
    }

    public double calcularFaturamentoPorCliente(String cpf) throws ClienteNaoEncontradoException {
        return buscarReservasPorCliente(cpf).stream()
                .mapToDouble(Reserva::getValorTotal)
                .sum();
    }

    public double calcularFaturamentoPorEspaco(Integer idEspaco) {
        return repositorioReservas.buscarReservas().stream()
                .filter(reserva -> reserva.getEspaco().getId() == idEspaco.intValue())
                .mapToDouble(Reserva::getValorTotal)
                .sum();
    }

    public double calcularFaturamentoTotal() {
        return repositorioReservas.buscarReservas().stream()
                .mapToDouble(Reserva::getValorTotal)
                .sum();
    }
}
