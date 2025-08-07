package untitled.src.excecoes;


public class EspacoIndisponivelException extends Exception {
    public EspacoIndisponivelException(String mensagem) {
        super(mensagem);
    }

    public EspacoIndisponivelException(int idEspaco, String data, String horario) {
        super("O espaço ID " + idEspaco + " não está disponível para " + data + " às " + horario + ".");
    }

    public EspacoIndisponivelException(String mensagem, Throwable cause) {
        super(mensagem, cause);
    }
}
