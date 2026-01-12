/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio_3;

import javax.swing.JOptionPane;

/**
 *
 * @author danie
 */
public class Ejercicio_3 {

    public static void main(String[] args) {
        ListaDoblementeEnlazada lista = new ListaDoblementeEnlazada();
        int opcion = 0;

        while (opcion != 4) {
            String menu = """
                          Men\u00fa de opciones:
                          1. Insertar una palabra
                          2. Mostrar la lista de fin a inicio
                          3. Eliminar una palabra
                          4. Salir""";

            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(null, menu + "\nIngrese su opción: "));
                switch (opcion) {
                    case 1:
                        String palabraInsertar = JOptionPane.showInputDialog(null, "Ingrese la palabra a insertar:");
                        lista.insertarPalabra(palabraInsertar);
                        break;
                    case 2:
                        lista.mostrarListaFinAInicio();
                        break;
                    case 3:
                        String palabraEliminar = JOptionPane.showInputDialog(null, "Ingrese la palabra a eliminar:");
                        lista.eliminarPalabra(palabraEliminar);
                        break;
                    case 4:
                        JOptionPane.showMessageDialog(null, "Saliendo del programa...");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida. Por favor, ingrese una opción del menú.");
                        break;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Saliendo del programa...");
                break;
            }
        }
        
    }
}
