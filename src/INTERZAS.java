import javax.swing.*;
import java.awt.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author geova
 */

public class INTERZAS extends JFrame {

    private JPanel panelPrincipal;
    private JLabel etiquetaTitulo;
    private JButton btnVerMenu, btnAgregarPlatillo, btnAgregarBebida, btnBuscar, btnEliminar, btnSalir;
    private JTextArea areaDatos;
    private JScrollPane barra;

    private Producto[] menu = new Producto[10];
    private int contador = 0;

    public INTERZAS() {
        setTitle("RESTAURANTE");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        contador = ArchivoTexto.cargarDatos(menu);

        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);

        etiquetaTitulo = new JLabel("MENÚ RESTAURANTE");
        etiquetaTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        etiquetaTitulo.setBounds(130, 20, 350, 30);
        panelPrincipal.add(etiquetaTitulo);

        areaDatos = new JTextArea();
        barra = new JScrollPane(areaDatos);
        barra.setBounds(30, 70, 530, 250);
        panelPrincipal.add(barra);

        btnVerMenu = new JButton("VER MENÚ");
        btnVerMenu.setBounds(30, 340, 160, 35);
        btnVerMenu.addActionListener(e -> verMenu());
        panelPrincipal.add(btnVerMenu);

        btnAgregarPlatillo = new JButton("AGREGAR PLATILLO");
        btnAgregarPlatillo.setBounds(200, 340, 160, 35);
        btnAgregarPlatillo.addActionListener(e -> agregarPlatillo());
        panelPrincipal.add(btnAgregarPlatillo);

        btnAgregarBebida = new JButton("AGREGAR BEBIDA");
        btnAgregarBebida.setBounds(370, 340, 160, 35);
        btnAgregarBebida.addActionListener(e -> agregarBebida());
        panelPrincipal.add(btnAgregarBebida);

        btnBuscar = new JButton("BUSCAR");
        btnBuscar.setBounds(30, 390, 160, 35);
        btnBuscar.addActionListener(e -> buscar());
        panelPrincipal.add(btnBuscar);

        btnEliminar = new JButton("ELIMINAR");
        btnEliminar.setBounds(200, 390, 160, 35);
        btnEliminar.addActionListener(e -> eliminar());
        panelPrincipal.add(btnEliminar);

        btnSalir = new JButton("SALIR");
        btnSalir.setBounds(370, 390, 160, 35);
        btnSalir.addActionListener(e -> System.exit(0));
        panelPrincipal.add(btnSalir);

        add(panelPrincipal);
        setVisible(true);
    }

    public void verMenu() {
        areaDatos.setText("");
        if (contador == 0) {
            areaDatos.setText("NO HAY PRODUCTOS");
            return;
        }
        for (int i = 0; i < contador; i++) {
            areaDatos.append(menu[i].toString() + "\nTOTAL: $" + menu[i].calcularTotal(1) + "\n----------------\n");
        }
    }

    public void agregarPlatillo() {
        if (contador >= 10) {
            JOptionPane.showMessageDialog(null, "MENÚ LLENO");
            return;
        }
        try {
            String n = JOptionPane.showInputDialog("NOMBRE:");
            double p = Double.parseDouble(JOptionPane.showInputDialog("PRECIO:"));
            String d = JOptionPane.showInputDialog("DESCRIPCIÓN:");
            boolean g = Boolean.parseBoolean(JOptionPane.showInputDialog("GUARNICIÓN (true/false):"));

            menu[contador] = new Platillo(n, p, d, g);
            contador++;
            ArchivoTexto.guardarDatos(menu, contador);
            JOptionPane.showMessageDialog(null, "AGREGADO");
            verMenu();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "DATOS INCORRECTOS");
        }
    }

    public void agregarBebida() {
        if (contador >= 10) {
            JOptionPane.showMessageDialog(null, "MENÚ LLENO");
            return;
        }
        try {
            String n = JOptionPane.showInputDialog("NOMBRE:");
            double p = Double.parseDouble(JOptionPane.showInputDialog("PRECIO:"));
            String d = JOptionPane.showInputDialog("DESCRIPCIÓN:");
            int t = Integer.parseInt(JOptionPane.showInputDialog("TAMAÑO ML:"));

            menu[contador] = new Bebida(n, p, d, t);
            contador++;
            ArchivoTexto.guardarDatos(menu, contador);
            JOptionPane.showMessageDialog(null, "AGREGADO");
            verMenu();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "DATOS INCORRECTOS");
        }
    }

    public void buscar() {
        String b = JOptionPane.showInputDialog("NOMBRE A BUSCAR:");
        areaDatos.setText("");
        boolean ok = false;
        for (int i = 0; i < contador; i++) {
            if (menu[i].getNombre().equalsIgnoreCase(b)) {
                areaDatos.setText("ENCONTRADO:\n" + menu[i].toString() + "\nTOTAL: $" + menu[i].calcularTotal(1));
                ok = true;
                break;
            }
        }
        if (!ok) areaDatos.setText("NO EXISTE");
    }

    public void eliminar() {
        String e = JOptionPane.showInputDialog("NOMBRE A ELIMINAR:");
        boolean ok = false;
        for (int i = 0; i < contador; i++) {
            if (menu[i].getNombre().equalsIgnoreCase(e)) {
                for (int j = i; j < contador - 1; j++) {
                    menu[j] = menu[j+1];
                }
                menu[contador-1] = null;
                contador--;
                ArchivoTexto.guardarDatos(menu, contador);
                JOptionPane.showMessageDialog(null, "ELIMINADO");
                verMenu();
                ok = true;
                break;
            }
        }
        if (!ok) JOptionPane.showMessageDialog(null, "NO SE ENCONTRÓ");
    }

    public static void main(String[] args) {
        new INTERZAS();
    }
}