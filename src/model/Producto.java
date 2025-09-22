package model;

public class Producto {
    private final String marca;
    private final String modelo;

    public Producto(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }

    @Override
    public String toString() {
        return marca + " " + modelo;
    }
}
