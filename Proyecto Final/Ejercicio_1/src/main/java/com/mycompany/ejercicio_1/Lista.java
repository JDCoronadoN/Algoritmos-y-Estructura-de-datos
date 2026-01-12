/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio_1;

import java.util.Random;
import java.util.LinkedList;
import java.util.Queue;
import javax.swing.JOptionPane;
/**
 *
 * @author danie
 */
public class Lista {
    public static void Crear_Lista(Queue<Integer> cola){
        Random random = new Random();
        cola.clear();
        for(int i = 0; i<10;i++){
            cola.offer(random.nextInt(100)+1);
        }
        
    }
    public static void eliminarImpares(Queue<Integer> cola){
        Queue<Integer> temp=new LinkedList<>();
        while(!cola.isEmpty()){
            int num=cola.poll();
            if(num%2==0){
                temp.offer(num);
            }
        }
        cola.addAll(temp);
    }
    public static void mostrarCola(Queue<Integer> cola){
        StringBuilder mensaje = new StringBuilder("Contenido de la cola");
        if(!cola.isEmpty()){
            for(Integer num:cola){
                mensaje.append(num).append(" ");
            }
        }
        else{
            mensaje.append("La cola esta vacía");
        }
        JOptionPane.showMessageDialog(null, mensaje.toString());
    }
}
