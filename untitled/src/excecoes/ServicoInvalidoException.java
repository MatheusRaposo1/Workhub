package untitled.src.excecoes;


public class ServicoInvalidoException extends Exception {
    public ServicoInvalidoException(String nomeServico) {
        super("O serviço '" + nomeServico + "' não é válido ou não está disponível.");
    }

    public ServicoInvalidoException(String mensagem, Throwable cause) {
        super(mensagem, cause);
    }
}
