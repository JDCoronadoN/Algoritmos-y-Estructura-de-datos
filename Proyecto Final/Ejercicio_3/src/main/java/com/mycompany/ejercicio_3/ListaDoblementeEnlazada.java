/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio_3;

import javax.swing.JOptionPane;

/**
 *
 * @author danie
 */
public class ListaDoblementeEnlazada {
    public Nodo cabeza;

    public ListaDoblementeEnlazada() {
        this.cabeza = null;
    }

    public void insertarPalabra(String palabra) {
        Nodo nuevoNodo = new Nodo(palabra);
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            nuevoNodo.siguiente = cabeza;
            cabeza.anterior = nuevoNodo;
            cabeza = nuevoNodo;
        }
        JOptionPane.showMessageDialog(null, "Palabra \"" + palabra + "\" insertada correctamente.");
    }

    public void mostrarListaFinAInicio() {
        StringBuilder lista = new StringBuilder("Lista de fin a inicio:\n");
        Nodo actual = cabeza;
        while (actual != null) {
            lista.append(actual.palabra).append("\n");
            actual = actual.siguiente;
        }
        JOptionPane.showMessageDialog(null, lista.toString());
    }

    public void eliminarPalabra(String palabra) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.palabra.equals(palabra)) {
                if (actual.anterior != null) {
                    actual.anterior.siguiente = actual.siguiente;
                } else {
                    cabeza = actual.siguiente;
                }
                if (actual.siguiente != null) {
                    actual.siguiente.anterior = actual.anterior;
                }
                JOptionPane.showMessageDialog(null, "Palabra \"" + palabra + "\" eliminada correctamente.");
                return;
            }
            actual = actual.siguiente;
        }
        JOptionPane.showMessageDialog(null, "La palabra \"" + palabra + "\" no se encontró en la lista.");
        }
    }
