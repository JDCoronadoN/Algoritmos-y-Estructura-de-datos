/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio_1;

import java.util.LinkedList;
import java.util.Queue;
import javax.swing.JOptionPane;

/**
 *
 * @author danie
 */
public class Ejercicio_1 {

    public static void main(String[] args) {
        Queue<Integer> cola=new LinkedList<>();
        int opcion=0;
        do{
            String menu="""
                        Menu de opciones
                        1. Crear una lista de 10 números enteros positivos aleatorios
                        2. Eliminar números impares en la cola
                        3. Mostrar la cola
                        4. Salir
                        """;
            try{
                opcion=Integer.parseInt(JOptionPane.showInputDialog(null, menu + "ingrese su opcion"));
                switch(opcion){
                    case 1:
                        Lista.Crear_Lista(cola);
                        JOptionPane.showMessageDialog(null, "Lista creada con éxito");
                        break;
                    case 2:
                        Lista.eliminarImpares(cola);
                        JOptionPane.showMessageDialog(null, "Números impares elminados");
                        break;
                    case 3:
                        Lista.mostrarCola(cola);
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
