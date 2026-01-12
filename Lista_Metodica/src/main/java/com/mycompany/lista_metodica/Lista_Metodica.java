/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lista_metodica;

import java.io.Closeable;
import javax.swing.JOptionPane;

/**
 *
 * @author danie
 */
public class Lista_Metodica {

    public static void main(String[] args) {
        Lista listita = new Lista();
        int opcion,el;
        do{
            try{
                opcion=Integer.parseInt(JOptionPane.showInputDialog(null, """
                                                                          1. Agregar un elemento al inicio de la lista
                                                                          2. Agregar un elemento al final de la lista
                                                                          3.Mostrar los datos de la lista
                                                                          4.Borrar un elemento al incio de la lista
                                                                          5.Borrar un elemento al final de la lista
                                                                          6.Borrar un elemento especifico de la lista
                                                                          7.Buscar un Elemento en la lista
                                                                          8.Salir"""));
                switch (opcion) {
                    case 1:
                        try{
                            el=Integer.parseInt(JOptionPane.showInputDialog(null,
                                    "Ingresa el elemento:",
                                    "insertado al inicio",3));
                            listita.AgregarAlInicio(el);
                            
                        }
                        catch(NumberFormatException n){
                            JOptionPane.showMessageDialog(null,"Error"+n.getMessage());
                        }
                        break;
                    case 2:
                        try{
                            el=Integer.parseInt(JOptionPane.showInputDialog(null,
                                    "Ingresa el elemento:",
                                    "insertado al inicio",3));
                            listita.AgregarAlFinal(el);
                            
                        }
                        catch(NumberFormatException n){
                            JOptionPane.showMessageDialog(null,"Error"+n.getMessage());
                        }
                        break;
                    case 3:
                        listita.mostrarLista();
                        break;
                    case 4:
                        listita.EliminarDelInicio();
                        break;
                    case 5:
                        listita.EliminarDelFinal();
                        break;
                    case 6:
                        el=Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el elmento que desea eliminar"));
                        listita.EliminarNodo(el);
                        break;
                    case 7:
                        el=Integer.parseInt(JOptionPane.showInputDialog(null, "Ingresa el elemento que desea buscar"));
                        if(listita.estaEnLista(el)==true){
                            JOptionPane.showMessageDialog(null, "El elemento esta en la lista");
                        }
                        else{
                            JOptionPane.showMessageDialog(null, "Elemento no encontrado en la lista");
                        }
                        break;
                    case 8:
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opcion incorrecta");
                }
            }
            catch(Exception e){
                JOptionPane.showMessageDialog(null, "Gracias por jugar");
                break;
            }
        }
        while(opcion!=8);
    }
}
