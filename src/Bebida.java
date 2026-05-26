/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author geova
 */


public class Bebida extends Producto {
    private int tamanio; // en mililitros

    // Constructor 1
    public Bebida(String nombre, double precio, int tamanio) {
        super(nombre, precio, "Sin descripción");
        this.tamanio = tamanio;
    }

    // Constructor 2
    public Bebida(String nombre, double precio, String descripcion, int tamanio) {
        super(nombre, precio, descripcion);
        this.tamanio = tamanio;
    }

    // POLIMORFISMO
    @Override
    public double calcularTotal(int cantidad) {
        double total = getPrecio() * cantidad;
        if (tamanio > 500) {
            total *= 1.16;
        }
        return total;
    }

    public int getTamanio() {
        return tamanio;
    }

    @Override
    public String toString() {
        return "🥤 BEBIDA | " + getNombre() + " | Precio: $" + getPrecio() + " | Tamaño: " + tamanio + "ml";
    }
}