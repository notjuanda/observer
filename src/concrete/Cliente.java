package concrete;

import model.Producto;
import observer.Observer;

public class Cliente implements Observer {
    private final String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void update(Producto producto) {
        System.out.println("[Cliente:" + nombre + "] Me avisaron: " + producto + " disponible");
    }

    public String getNombre() {
        return nombre;
    }
}
