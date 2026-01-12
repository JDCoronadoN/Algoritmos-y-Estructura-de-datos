/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio_2;

import java.util.Random;
import java.util.Stack;
import javax.swing.JOptionPane;

/**
 *
 * @author danie
 */
public class Ejercicio_2 {

    public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        Random random= new Random();
        int opcion = 0;
        do{
            String menu="""
                        Menu de opciones
                        1. Crear una lista de 10 números enteros positivos aleatorios
                        2. Mostrar la pila
                        3. Número mayor de la pila
                        4. Salir
                        """;
            try{
                opcion=Integer.parseInt(JOptionPane.showInputDialog(null, menu + "ingrese su opcion"));
                switch(opcion){
                    case 1:
                        Lista.crearListaAleatoria(pila, random);
                        JOptionPane.showMessageDialog(null, "Lista creada con éxito");
                        break;
                    case 2:
                        Lista.mostrarPila(pila);
                        break;
                    case 3:
                        Lista.devolverMayorEntero(pila);
                        break;
                    case 4:
                        JOptionPane.showMessageDialog(null, "Saliendo del programa");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no valida");
                        break;
                }
            }
            catch(NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Saliendo, gracias por jugar");
                break;
            }
        }
        while(opcion!=4);
        
    }
}
