package untitled.src.controle;


import untitled.src.entidades.Reserva;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RepositorioReservas implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Map<Integer, Reserva> reservas;

    public RepositorioReservas(){
        this.reservas = new HashMap<>();
    }

    public void cadastrarReserva(Reserva reserva) {
        this.reservas.put(reserva.getId(),reserva);
    }

    public List<Reserva> buscarReservaPorEspaco(int id) {
        return this.reservas.values().stream().filter(reserva -> {
            if (reserva.getEspaco().getId()==id){
                return true;
            }
            return false;
        }).toList();
    }

    public Reserva buscarReservaPorId(int id) {
        return reservas.get(id);
    }

    public void deletarReserva(Integer id) {
        reservas.remove(id);
    }

    public List<Reserva>buscarReservas() {
        return reservas.values().stream().toList();
    }

    public Reserva atualizarReserva(Reserva reserva) {
        this.reservas.replace(reserva.getId(),reserva);
        return reserva;
    }

    public Map<Integer, Reserva> getReservas() {
        return reservas;
    }
}
