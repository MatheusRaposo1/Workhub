package untitled.src.controle;

import untitled.src.entidades.Espaco;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RepositorioEspacos implements Serializable {

    private static final long serialVersionUID = 1L;
    private final Map<Integer, Espaco> espacos;

    public RepositorioEspacos(){

        this.espacos = new HashMap<>();

    }

    public void cadastrarEspaco(Espaco espaco) {
        espacos.put(espaco.getId(),espaco);
    }

    public void deletarEspaco(Integer id) {
        espacos.remove(id);
    }

    public Espaco buscarEspaco(Integer id) {
        return espacos.get(id);
    }

    public List<Espaco> buscarEspacos() {
        return espacos.values().stream().toList();
    }

    public Map<Integer, Espaco> getEspacos() {
        return espacos;
    }
}
