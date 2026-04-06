/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller.evaluativo;
import java.util.Scanner;
import javax.swing.JOptionPane;
/**
 *
 * @author USER
 */
public class evaluacion2ciclo {
    public static void main(String[]args){
    int numaleatorio=99, intentos=10, contador=0;
    Scanner teclado= new Scanner(System.in);
    do{
    System.out.print("Intenta adivinar el numero del 1 al 100"+"\n");
    System.out.print("Digite un numero del 1 la 100 ¡Buena suerte!"+"\n");
    contador = teclado.nextInt();
    
    if(contador < numaleatorio){
    System.out.print("El numero que buscas es mayor"+"\n");
    intentos= intentos -1;
    System.out.print("Te quedan" +intentos+ "¡Buena suerte!"+"\n");
    }
    else if(contador > numaleatorio){
      System.out.print("El numero que buscas es menor "+"\n");
      intentos = intentos -1;
      System.out.print("Te quedan"+intentos);
     }
    }
    while(contador != numaleatorio && intentos>0);
        if (contador== 0){
        System.out.print("Te quedaste sin intentos buena suerte la proxima"+intentos+"\n");
        }
    }    
}
