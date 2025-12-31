package arbol;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.BorderLayout;
import java.awt.*;
import java.awt.event.*;
public class ArbolGUI {
    private Pantalla pantalla;
    private ArbolBinario arbol;
    private JPanel botonSeleccionado;
    private Color colorOriginal;

    public ArbolGUI() {
        // Inicializa la pantalla
        pantalla = new Pantalla();
        pantalla.setVisible(true);

        // Inicialización del árbol binario con los precios
        arbol = new ArbolBinario();
        double[] precios = {3.7040, 3.7226, 3.8241, 3.7811, 3.6755, 3.5873, 3.6102, 3.6561, 3.7044, 3.7613, 3.7774, 3.8276};
        for (double precio : precios) {
            arbol.insertar(precio);
        }
        colorOriginal = pantalla.getBotonInorden().getBackground(); // Asegúrate de que esto se ejecute antes de cambiar cualquier color de fondo.
        botonSeleccionado = null;

        // Agregar listeners a los componentes de pantalla
        pantalla.getTextFieldBuscar().addActionListener(e -> buscarPrecio());
        pantalla.getBotonBuscar().addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                buscarPrecio();
            }
        });
        MouseAdapter botonListener = new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                // Restablece el color del botón previo si existe uno
                if (botonSeleccionado != null) {
                    botonSeleccionado.setBackground(colorOriginal);
                }
                // Cambia el color del nuevo botón seleccionado
                JPanel botonActual = (JPanel) e.getSource();
                botonActual.setBackground(Color.GREEN); // El color que desees para el botón seleccionado
                botonSeleccionado = botonActual;
                
                // Dependiendo del botón seleccionado, muestra el recorrido correspondiente
                if (botonActual == pantalla.getBotonInorden()) {
                    mostrarRecorrido("inorden");
                } else if (botonActual == pantalla.getBotonPreorden()) {
                    mostrarRecorrido("preorden");
                } else if (botonActual == pantalla.getBotonPostorden()) {
                    mostrarRecorrido("postorden");
                }
            }
        };

        // Agregar el listener a los botones de recorrido
        pantalla.getBotonInorden().addMouseListener(botonListener);
        pantalla.getBotonPreorden().addMouseListener(botonListener);
        pantalla.getBotonPostorden().addMouseListener(botonListener);
    }

    private void buscarPrecio() {
        try {
            double precio = Double.parseDouble(pantalla.getTextFieldBuscar().getText());
            Nodo encontrado = arbol.buscar(precio);
            if (encontrado != null) {
                mostrarEnPanel("Precio encontrado: " + encontrado.precio, pantalla.getPanelResultados());
            } else {
                mostrarEnPanel("Precio no encontrado.", pantalla.getPanelResultados());
            }
        } catch (NumberFormatException ex) {
            mostrarEnPanel("Por favor ingrese un número válido.", pantalla.getPanelResultados());
        }
    }

    private void restablecer() {
        pantalla.getTextFieldBuscar().setText("");
        mostrarEnPanel("", pantalla.getPanelResultados());
    }

    private void mostrarRecorrido(String tipo) {
        String recorrido;
        switch (tipo) {
            case "inorden":
                recorrido = arbol.recorridoInorden();
                break;
            case "preorden":
                recorrido = arbol.recorridoPreorden();
                break;
            case "postorden":
                recorrido = arbol.recorridoPostorden();
                break;
            default:
                recorrido = "Tipo de recorrido no reconocido.";
                break;
        }
        mostrarEnPanel(recorrido, pantalla.getPanelRecorridos());
    }

    private void mostrarEnPanel(String texto, JPanel panel) {
        JTextArea textArea = new JTextArea(texto);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        panel.removeAll();
        panel.setLayout(new BorderLayout());
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.revalidate();
        panel.repaint();
    }

    public static void main(String[] args) {
        // Ejecuta la interfaz gráfica
        SwingUtilities.invokeLater(() -> new ArbolGUI());
    }
}
