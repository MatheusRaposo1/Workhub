package untitled.src.entidades;

public class Estacionamento implements ServicoAdicional{
    private static final long serialVersionUID = 1L;

    @Override
    public String getDescricao() {
        return "Estacionamento";
    }

    @Override
    public double getValorTotal() {
        return 6.00;
    }
}
