package untitled.src.excecoes;


public class FalhaPersistenciaException extends Exception {
    public FalhaPersistenciaException(String mensagem) {
        super("Erro na persistência de dados: " + mensagem);
    }

    public FalhaPersistenciaException(String operacao, String arquivo, Throwable cause) {
        super("Falha ao " + operacao + " o arquivo " + arquivo + ": " + cause.getMessage(), cause);
    }

    public FalhaPersistenciaException(String mensagem, Throwable cause) {
        super("Erro na persistência de dados: " + mensagem, cause);
    }
}
