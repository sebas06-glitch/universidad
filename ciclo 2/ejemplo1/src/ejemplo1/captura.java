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
public class captura {
    public static void main(String[]args){
        int a=0, b=0, s=0, r=0, m=0, d1=0, d2=0;
        Scanner teclado= new Scanner(System.in);
        System.out.print("Digite el primer numero");
        a = teclado.nextInt();
        System.out.print("Digite el segundo numero");
        b =teclado.nextInt();
        s=a+b;
        r=a-b;
        m=a*b;
        d1=a/b;
        d2=a%b;
        System.out.print("La suma es: "+s+"\n");
        System.out.print("La resta es: "+r+"\n");
        System.out.print("La multiplicacion es: "+m+"\n");
        System.out.print("La division es: "+d1+"\n");
        System.out.print("La divison mod es: "+d2+"\n");
    
    }
}
