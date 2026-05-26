
import java.io.FileWriter;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.IOException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author geova
 */

    



public class ArchivoTexto {
    private static final String ARCHIVO = "menu_fastfut.txt";

    public static void guardarDatos(Producto[] lista, int cantidad) {
        try {
            FileWriter escribir = new FileWriter(ARCHIVO);
            PrintWriter imprimir = new PrintWriter(escribir);

            for (int i = 0; i < cantidad; i++) {
                imprimir.println(lista[i].getNombre() + ";" + lista[i].getPrecio() + ";" + lista[i].getDescripcion());
            }

            imprimir.close();
            escribir.close();

        } catch (IOException e) {
            System.out.println("❌ Error al guardar: " + e.getMessage());
        }
    }

    public static int cargarDatos(Producto[] lista) {
        int cantidad = 0;
        try {
            FileReader leer = new FileReader(ARCHIVO);
            BufferedReader lectura = new BufferedReader(leer);
            String linea;

            while ((linea = lectura.readLine()) != null && cantidad < lista.length) {
                String[] partes = linea.split(";");
                String nom = partes[0];
                double pre = Double.parseDouble(partes[1]);
                String desc = partes[2];

                if(nom.equalsIgnoreCase("refresco") || nom.equalsIgnoreCase("agua") || nom.equalsIgnoreCase("jugo")){
                    lista[cantidad] = new Bebida(nom, pre, desc, 500);
                } else {
                    lista[cantidad] = new Platillo(nom, pre, desc, true, 15);
                }

                cantidad++;
            }

            lectura.close();
            leer.close();

        } catch (IOException | NumberFormatException e) {
            cantidad = 0;
        }
        return cantidad;
    }
}