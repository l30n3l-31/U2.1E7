public class Plato {
    private String nombre;
    private double precio;
    private int tiempoEstimadoMinutos;

    public Plato(String nombre, double precio, int tiempoEstimadoMinutos) {
        this.nombre = nombre;
        this.precio = precio;
        this.tiempoEstimadoMinutos = tiempoEstimadoMinutos;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getTiempoEstimadoMinutos() {
        return tiempoEstimadoMinutos;
    }

    @Override
    public String toString() {
        return nombre + " ($" + precio + ", " + tiempoEstimadoMinutos + " min)";
    }
}