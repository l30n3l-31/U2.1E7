public class Mozo {
    private String nombre;

    public Mozo(String nombre) {
        this.nombre = nombre;
    }

    public void enviarPedidoACocina(Pedido pedido, Cocina cocina) {
        System.out.println("[Mozo " + nombre + "] Enviando comanda de Mesa #" + pedido.getNumeroMesa() + " a cocina...");
        cocina.recibirComanda(pedido);
    }
}