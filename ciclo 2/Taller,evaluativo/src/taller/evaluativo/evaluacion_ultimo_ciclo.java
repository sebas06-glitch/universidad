/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller.evaluativo;
import java.util.Random;


public class evaluacion_ultimo_ciclo {
   public static void main(String[]args){
       int[] xd= new int[20];
       Random aleat= new Random();
       for(int i=0; i<xd.length;i++){
       xd[i]= aleat.nextInt(100)+1;
       System.out.println("Posicion "+i+" : "+xd[i]);
       }
   
   }
}

