package untitled.src.excecoes;


public class ClienteJaCadastradoException extends Exception {
    public ClienteJaCadastradoException(String cpf) {
        super("Cliente com CPF " + cpf + " já está cadastrado no sistema.");
    }

    public ClienteJaCadastradoException(String cpf, Throwable cause) {
        super("Cliente com CPF " + cpf + " já está cadastrado no sistema.", cause);
    }
}
