public class Main {
    public static void main(String[] args) {
        Tienda tienda = new Tienda(10); // stock inicial

        Cliente c1 = new Cliente(tienda, 5, "Cliente 1");
        Cliente c2 = new Cliente(tienda, 8, "Cliente 2");
        Cliente c3 = new Cliente(tienda, 3, "Cliente 3");

        c1.start();
        c2.start();
        c3.start();
    }
}
