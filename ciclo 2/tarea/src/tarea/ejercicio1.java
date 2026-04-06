/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class ejercicio1 {
    
    public static void main(String[] args){
    
       String nombre, apellido, email, n;
       Scanner teclado= new Scanner(System.in);
       System.out.print("Digite su nomrbe");
       nombre= teclado.next();
       System.out.print("Su nombre es: "+nombre+"\n");
       
       System.out.print("Digite su apellido");
       apellido= teclado.next();
       System.out.print("Su nombre es: "+apellido+"\n");
       
       System.out.print("Digite su correo: ");
       email= teclado.next();
       System.out.print("Su correo es: "+email+"\n");
       
        System.out.print("Digite su año de nacimiento: ");
       teclado.nextInt();
        String e = null;
       System.out.print("Su edad es: "+e+"\n");
    }
}
