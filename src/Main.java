import concrete.Cliente;
import concrete.Tienda;
import model.Producto;

public class Main {
    public static void main(String[] args) {
        Tienda tienda = new Tienda();

        Cliente juan = new Cliente("Juan");
        Cliente ana  = new Cliente("Ana");

        tienda.suscribir(juan);
        tienda.suscribir(ana);

        tienda.nuevoProducto(new Producto("Apple", "iPhone 16"));

        tienda.desuscribir(ana);
        tienda.nuevoProducto(new Producto("Samsung", "S25 Ultra"));
    }
}
