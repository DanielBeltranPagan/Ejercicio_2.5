public class Cliente extends Thread {
    private Tienda tienda;
    private int cantidad;

    public Cliente(Tienda tienda, int cantidad, String nombre) {
        super(nombre); // asigna nombre al hilo (Cliente 1, Cliente 2, etc.)
        this.tienda = tienda;
        this.cantidad = cantidad;
    }

    @Override
    public void run() {
        tienda.comprarProducto(getName(), cantidad);
    }
}
