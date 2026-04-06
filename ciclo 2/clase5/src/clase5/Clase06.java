/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clase5;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class Clase06 {
   public static void main(String[]args){
   char caracter;
   int n=0;
   Scanner teclado = new Scanner(System.in);
   do{
       System.out.print("Digite un numero");
       n=teclado.nextInt();
       System.out.print("Desea continuar S = si/ N = no");
       caracter=teclado.next().charAt(0);
   }
   while(caracter !='N'&&caracter !='n');
    System.out.print("Salio del programa");
   }
}
