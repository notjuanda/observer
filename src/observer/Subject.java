package observer;

import model.Producto;

public interface Subject {
    void suscribir(Observer o);
    void desuscribir(Observer o);
    void notificar(Producto producto);
}
