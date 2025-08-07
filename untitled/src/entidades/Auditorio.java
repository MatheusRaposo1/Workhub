package untitled.src.entidades;

public class Auditorio extends Espaco{
   private static final long serialVersionUID = 1L;
    private String tipo;
    private String descricaoCompleta;

    public Auditorio(int id,  double valorHora, String nome,String tipo, String descricaoCompleta) {
        super(id,  valorHora, nome);
        this.tipo = tipo;
        this.descricaoCompleta = descricaoCompleta;
    }

    @Override
    public String getTipo() {
        return tipo;
    }

    @Override
    public String getDescricaoCompleta() {
        return descricaoCompleta;
    }
}
