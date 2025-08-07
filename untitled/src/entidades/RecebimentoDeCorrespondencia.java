package untitled.src.entidades;

public class RecebimentoDeCorrespondencia implements ServicoAdicional{
    private static final long serialVersionUID = 1L;

    @Override
    public String getDescricao() {
        return "Local para receber encomendas";
    }

    @Override
    public double getValorTotal() {
        return 10.00;
    }
}
