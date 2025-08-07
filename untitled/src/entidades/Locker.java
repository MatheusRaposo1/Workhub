package untitled.src.entidades;

public class Locker implements ServicoAdicional{
    private static final long serialVersionUID = 1L;

    @Override
    public String getDescricao() {
        return "Um armario para guardar suas coisas";
    }

    @Override
    public double getValorTotal() {
        return 5.00;
    }
}
