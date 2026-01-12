/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lista_metodica;

/**
 *
 * @author danie
 */
public class Metodos {
    public int dato;
    public Metodos siguiente;
    
    public Metodos(int d){
        this.dato=d;
        this.siguiente=null;
        
    }
    public Metodos(int d, Metodos n){
        dato=d;
        siguiente=n;
    }
}
