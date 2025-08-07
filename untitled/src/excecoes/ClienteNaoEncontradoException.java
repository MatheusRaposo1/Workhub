package untitled.src.excecoes;


public class ClienteNaoEncontradoException extends Exception {
    public ClienteNaoEncontradoException(String cpf) {
        super("Cliente com CPF " + cpf + " não foi encontrado no sistema.");
    }

    public ClienteNaoEncontradoException(String cpf, Throwable cause) {
        super("Cliente com CPF " + cpf + " não foi encontrado no sistema.", cause);
    }
}
