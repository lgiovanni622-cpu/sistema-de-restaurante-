/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author geova
 */

    

public class Platillo extends Producto {
    private int tiempoPreparacion;
    private boolean guarnicion;

    // Constructor 1
    public Platillo(String nombre, double precio, String descripcion, boolean guarnicion, int tiempoPreparacion) {
        super(nombre, precio, descripcion);
        this.guarnicion = guarnicion;
        this.tiempoPreparacion = tiempoPreparacion;
    }

    // Constructor 2
    public Platillo(String nombre, double precio, String descripcion, boolean guarnicion) {
        super(nombre, precio, descripcion);
        this.guarnicion = guarnicion;
        this.tiempoPreparacion = 15;
    }

    // POLIMORFISMO
    @Override
    public double calcularTotal(int cantidad) {
        return getPrecio() * cantidad;
    }

    public int getTiempoPreparacion() {
        return tiempoPreparacion;
    }

    public boolean isGuarnicion() {
        return guarnicion;
    }

    @Override
    public String toString() {
        return "🍽️ PLATILLO | " + getNombre() + " | Precio: $" + getPrecio() + " | Tiempo: " + tiempoPreparacion + "min";
    }
}