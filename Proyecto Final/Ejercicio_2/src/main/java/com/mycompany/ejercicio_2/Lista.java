/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio_2;

import java.util.Random;
import java.util.Stack;
import javax.swing.JOptionPane;

/**
 *
 * @author danie
 */
public class Lista {
    public static void crearListaAleatoria(Stack<Integer> pila, Random random) {
        pila.clear();
        for (int i = 0; i < 10; i++) {
            pila.push(random.nextInt(100) + 1);
        }
    }
    public static void mostrarPila(Stack<Integer> pila) {
        StringBuilder contenidoPila = new StringBuilder("Contenido de la pila:\n");
        if (!pila.isEmpty()) {
            for (Integer num : pila) {
                contenidoPila.append(num).append(" ");
            }
        } else {
            contenidoPila.append("La pila está vacía");
        }
        JOptionPane.showMessageDialog(null, contenidoPila.toString());
    }
    public static void devolverMayorEntero(Stack<Integer> pila) {
        if (!pila.isEmpty()) {
            int mayor = pila.peek();
            for (int num : pila) {
                if (num > mayor) {
                    mayor = num;
                }
            }
            JOptionPane.showMessageDialog(null, "El mayor entero en la pila es: " + mayor);
        } else {
            JOptionPane.showMessageDialog(null, "La pila está vacía, no hay mayor entero.");
        }
    }
}
