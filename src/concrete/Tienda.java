package concrete;

import model.Producto;
import observer.Observer;
import observer.Subject;

import java.util.HashSet;
import java.util.Set;

public class Tienda implements Subject {
    private final Set<Observer> clientes = new HashSet<>();

    @Override
    public void suscribir(Observer o) {
        clientes.add(o);
    }

    @Override
    public void desuscribir(Observer o) {
        clientes.remove(o);
    }

    @Override
    public void notificar(Producto producto) {
        for (Observer c : clientes) {
            c.update(producto);
        }
    }

    // Evento del dominio
    public void nuevoProducto(Producto p) {
        System.out.println("\n[Tienda] ¡Nuevo producto! " + p);
        notificar(p);
    }
}
