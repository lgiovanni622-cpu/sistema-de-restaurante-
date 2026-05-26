import java.util.Scanner;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author geova
 */




import java.util.Scanner;

public class SistemaRestaurante {
    private static Producto[] menu = new Producto[10];
    private static int contador = 0;
    private static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        contador = ArchivoTexto.cargarDatos(menu);

        System.out.println("=====================================");
        System.out.println("      🍴 RESTAURANTE FAST FUT 🍴     ");
        System.out.println("=====================================");

        int opcion;
        do {
            System.out.println("\n📋 MENÚ PRINCIPAL");
            System.out.println("1. Ver todo el menú");
            System.out.println("2. Agregar Platillo");
            System.out.println("3. Agregar Bebida");
            System.out.println("4. Buscar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Salir");
            System.out.print("👉 Elige una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    verMenu();
                    break;

                case 2:
                    agregarPlatillo();
                    break;

                case 3:
                    agregarBebida();
                    break;

                case 4:
                    buscarProducto();
                    break;

                case 5:
                    eliminarProducto();
                    break;

                case 6:
                    System.out.println("\n👋 Gracias por usar el sistema FAST FUT");
                    System.out.println("💾 Todos los datos quedaron guardados");
                    break;

                default:
                    System.out.println("⚠️ Opción inválida, intenta de nuevo");
            }

        } while (opcion != 6);

        entrada.close();
    }

    public static void verMenu() {
        System.out.println("\n--- 📜 MENÚ COMPLETO ---");
        if (contador == 0) {
            System.out.println("⚠️ No hay productos registrados");
            return;
        }

        for (int i = 0; i < contador; i++) {
            System.out.println(menu[i]);
            System.out.println("💲 Precio total: $" + menu[i].calcularTotal(1));
            System.out.println("---------------------------");
        }
    }

    public static void agregarPlatillo() {
        if (contador >= menu.length) {
            System.out.println("❌ El menú está lleno");
            return;
        }

        System.out.println("\n--- AGREGAR PLATILLO ---");
        System.out.print("Nombre: ");
        String nombre = entrada.nextLine();
        System.out.print("Precio: ");
        double precio = entrada.nextDouble();
        entrada.nextLine();
        System.out.print("Descripción: ");
        String descripcion = entrada.nextLine();
        System.out.print("¿Tiene guarnición? (true/false): ");
        boolean guarnicion = entrada.nextBoolean();

        menu[contador] = new Platillo(nombre, precio, descripcion, guarnicion);
        contador++;
        ArchivoTexto.guardarDatos(menu, contador);
        System.out.println("✅ Platillo agregado y guardado!");
    }

    public static void agregarBebida() {
        if (contador >= menu.length) {
            System.out.println("❌ El menú está lleno");
            return;
        }

        System.out.println("\n--- AGREGAR BEBIDA ---");
        System.out.print("Nombre: ");
        String nombre = entrada.nextLine();
        System.out.print("Precio: ");
        double precio = entrada.nextDouble();
        entrada.nextLine();
        System.out.print("Descripción: ");
        String descripcion = entrada.nextLine();
        System.out.print("Tamaño en ml: ");
        int tamanio = entrada.nextInt();

        menu[contador] = new Bebida(nombre, precio, descripcion, tamanio);
        contador++;
        ArchivoTexto.guardarDatos(menu, contador);
        System.out.println("✅ Bebida agregada y guardada!");
    }

    public static void buscarProducto() {
        System.out.print("\n🔍 Nombre del producto a buscar: ");
        String buscar = entrada.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < contador; i++) {
            if (menu[i].getNombre().equalsIgnoreCase(buscar)) {
                System.out.println("✅ Producto encontrado:");
                System.out.println(menu[i]);
                System.out.println("💲 Precio total: $" + menu[i].calcularTotal(1));
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("❌ Producto no existe en el menú");
        }
    }

    public static void eliminarProducto() {
        System.out.print("\n🗑️ Nombre del producto a eliminar: ");
        String eliminar = entrada.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < contador; i++) {
            if (menu[i].getNombre().equalsIgnoreCase(eliminar)) {
                for (int j = i; j < contador - 1; j++) {
                    menu[j] = menu[j + 1];
                }
                menu[contador - 1] = null;
                contador--;
                encontrado = true;
                ArchivoTexto.guardarDatos(menu, contador);
                System.out.println("✅ Producto eliminado");
                break;
            }
        }

        if (!encontrado) {
            System.out.println("❌ No se encontró el producto");
        }
    }
}