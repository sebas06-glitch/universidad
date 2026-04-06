/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller.evaluativo;
import java.util.Scanner;

public class ejercicio2eval {
    public static void main(String[]args){
    int num=0,contador=0, mayor=0, igual=0, menor=0;
    Scanner teclado= new Scanner(System.in);
    System.out.print("Introduzca la cantidad de numeros que va a introducir");
    contador= teclado.nextInt();
    do{
    if(contador<=0){
    System.out.print("La cantidad de numero ingresados no son validos, seleccione otro numero");
    contador= teclado.nextInt();
        }
    }while(contador<=0);
    while (contador>0){
    System.out.print("Digite un numero");
    num= teclado.nextInt();
    contador=contador-1;
    if(num>0){
    mayor++;
    }
    else if(num<=0){
    menor++;
    }
    else{
    igual++;    
    }
    }
    System.out.print("Es mayor que 0:"+mayor+"\n");
    System.out.print("Es menor que 0:"+menor+"\n");
    System.out.print("Es igual que 0:"+igual+"\n");
    
    }  
}
