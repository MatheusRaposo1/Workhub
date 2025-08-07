package untitled.src.entidades;

public class CafePremium implements ServicoAdicional {
    private static final long serialVersionUID = 1L;

    @Override
    public String getDescricao() {
        return "Café Da mais alta qualidade e com um gosto incrivel!!!!";
    }

    @Override
    public double getValorTotal() {
        return 12.00;
    }
}
