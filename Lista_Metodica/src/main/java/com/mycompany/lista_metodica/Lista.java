/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lista_metodica;

import javax.swing.JOptionPane;
import javax.swing.SpringLayout;

/**
 *
 * @author danie
 */
public class Lista {
    protected Metodos inicio,fin;
    public Lista(){
        inicio=null;
        fin=null;
    }
    public void AgregarAlInicio(int elemento){
        inicio = new Metodos(elemento, inicio);
        if(fin==null){
            fin=inicio;
        }
    }
    public void mostrarLista(){
        Metodos recorrer=inicio;
        if(Vacio()){
            JOptionPane.showMessageDialog(null, "La lista esta vacía");
        }
        else{
        while(recorrer!=null){
            System.out.print("["+recorrer.dato+"]------->");
            recorrer=recorrer.siguiente;
        }
        System.out.println("");
        }
    }
    public boolean Vacio(){
        if(inicio==null){
            return true;
        }else{
            return false;
        }
    }
    public void AgregarAlFinal(int elemento){
        if(!Vacio()){
            fin.siguiente=new Metodos(elemento);
            fin=fin.siguiente;
        }
        else{
            inicio=fin=new Metodos(elemento);
        }
    }
    public void EliminarDelInicio(){
        if(Vacio()){
            JOptionPane.showMessageDialog(null, "La lista esta vacía");
        }
        else{
        if(inicio==fin){
            inicio=fin=null;
        }
        else{
            int elemento=inicio.dato;
            inicio=inicio.siguiente;
            JOptionPane.showMessageDialog(null, elemento+" eliminado con exito");
            }
        }
    }
    public void EliminarDelFinal(){
        if(Vacio()){
            JOptionPane.showMessageDialog(null,"La lista esta vacía");
        }
        else{
        if(inicio==fin){
            inicio=fin=null;
        }
        else{
            int elemento=fin.dato;
             Metodos temporal=inicio;
             while(temporal.siguiente!=fin){
                 temporal=temporal.siguiente;
             }
             fin=temporal;
             fin.siguiente=null;
             JOptionPane.showMessageDialog(null,elemento+" eliminado con exito");
            }
        }
    }
    public void EliminarNodo(int elemento){
        if(Vacio()){
            JOptionPane.showMessageDialog(null, "La lista esta vacía");
        }
        else{
            if(inicio==fin && elemento==inicio.dato){
                inicio=fin=null;
            }
            else{
                if(elemento==inicio.dato){
                    inicio=inicio.siguiente;
                }
                else{
                    Metodos anterior,temporal;
                    anterior=inicio;
                    temporal=inicio.siguiente;
                    while(temporal!=null && temporal.dato!=elemento){
                        anterior=anterior.siguiente;
                        temporal=temporal.siguiente;
                    }
                    if(temporal!=null){
                        anterior.siguiente=temporal.siguiente;
                        if(temporal==fin){
                            fin=anterior;
                        }
                    }
                }
            }
        }
    }
    public boolean estaEnLista(int elemento){
        if(Vacio()){
            JOptionPane.showMessageDialog(null, "La lista esta vacía");
            return false;
        }
        else{
        Metodos temporal=inicio;
        while(temporal!=null && temporal.dato!=elemento){
            temporal=temporal.siguiente;
            }
            return temporal!=null;
        }
    }
}
