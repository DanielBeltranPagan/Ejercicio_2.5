public class Tienda {
    private int stock;

    public Tienda(int stockInicial) {
        this.stock = stockInicial;
    }

    public synchronized void comprarProducto(String nombreCliente, int cantidad) {
        if (cantidad <= stock) {
            System.out.println(nombreCliente + " compró " + cantidad + " productos.");
            stock -= cantidad;
            System.out.println("Stock disponible: " + stock);
        } else {
            System.out.println(nombreCliente + " intentó comprar " + cantidad +
                    " productos, pero no hay suficiente stock.");
        }
    }
}
