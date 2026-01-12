/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio_3;

/**
 *
 * @author danie
 */
public class Nodo {
    String palabra;
    Nodo siguiente;
    Nodo anterior;

    Nodo(String palabra) {
        this.palabra = palabra;
        this.siguiente = null;
        this.anterior = null;
    }
}
