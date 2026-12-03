import java.util.LinkedList;
import java.util.Queue;

public class Cocina {
    private Queue<Pedido> colaPendientes;

    public Cocina() {
        this.colaPendientes = new LinkedList<>();
    }

    public void recibirComanda(Pedido pedido) {
        if (pedido != null) {
            colaPendientes.add(pedido);
            System.out.println("[Cocina] Comanda agregada a pendientes: " + pedido);
        }
    }

    public void mostrarEstadoCocina() {
        System.out.println("=== Estado de Cocina (Pedidos pendientes: " + colaPendientes.size() + ") ===");
        for (Pedido p : colaPendientes) {
            System.out.println("  - " + p);
        }
    }
}