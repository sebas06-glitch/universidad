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
public class desiciones {
    public static void main(String[]args){
        int a=0, r=0;
        Scanner teclado= new Scanner(System.in);
        System.out.print("Digite un numero: ");
        a= teclado.nextInt();
        r=a%2;
        if(r==0){
                System.out.print("El numero digitado es par");
        }
        if(r>0){
            System.out.print("El numero digitado es impar");
        }
    }
}
