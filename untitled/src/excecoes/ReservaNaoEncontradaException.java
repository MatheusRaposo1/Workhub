package untitled.src.excecoes;


public class ReservaNaoEncontradaException extends Exception {
    public ReservaNaoEncontradaException(int idReserva) {
        super("Reserva com ID " + idReserva + " não foi encontrada no sistema.");
    }

    public ReservaNaoEncontradaException(String mensagem) {
        super(mensagem);
    }

    public ReservaNaoEncontradaException(String mensagem, Throwable cause) {
        super(mensagem, cause);
    }
}
