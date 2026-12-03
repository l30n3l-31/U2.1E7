public class Main {
    public static void main(String[] args) {
        Cocina cocina = new Cocina();
        Mozo mozo = new Mozo("Julián");

        Pedido pedidoMesa4 = new Pedido(4);
        pedidoMesa4.agregarPlato(new Plato("Milanesa a la napolitana", 9500.0, 20));
        pedidoMesa4.agregarPlato(new Plato("Papas fritas", 4200.0, 12));
        pedidoMesa4.agregarPlato(new Plato("Flan casero", 3100.0, 5));

        mozo.enviarPedidoACocina(pedidoMesa4, cocina);
        cocina.mostrarEstadoCocina();
    }
}