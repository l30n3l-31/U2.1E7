import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int numeroMesa;
    private List<Plato> platos;

    public Pedido(int numeroMesa) {
        this.numeroMesa = numeroMesa;
        this.platos = new ArrayList<>();
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public List<Plato> getPlatos() {
        return platos;
    }

    public void agregarPlato(Plato plato) {
        if (plato != null) {
            platos.add(plato);
        }
    }

    @Override
    public String toString() {
        return "Pedido Mesa #" + numeroMesa + " -> " + platos;
    }
}