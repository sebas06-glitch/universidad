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
public class numero4 {
    public static void main(String[]args){
    Scanner teclado= new Scanner (System.in);
    int c=1, n=0,r=0;
    System.out.print("Digite el numero de tabla multiplicar ");
    n= teclado.nextInt();
    while(c<5){
        r=c*n;
        System.out.print(+c+"*"+n+"="+r);
        c=c++;
    }
    
    }
}
