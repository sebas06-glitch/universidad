/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemplo1;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class numeros {
    public static void main(String[]args){
     int a=0;
     double s=0;
     Scanner teclado = new Scanner(System.in);
    System.out.print("Digite un numero entero");
     a= teclado.nextInt();
     System.out.print("Digite un numero real");
     s= teclado.nextDouble();
     
     System.out.print("El numero entero es: "+a+"\n");
     System.out.print("El numero real es: "+s+"\n");
     }
}
