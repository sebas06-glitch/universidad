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
public class desiciones2 {
    public static void main(String[]args){
        String nom;
        char sexo;
        char civil;
        int edad=0,an=0,ac=2024;
        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite su nombre");
        nom= teclado.next();
        System.out.print("Digite su sexo, F: Femenino/ M:Masculino");
        sexo= teclado.next().charAt(0);
        System.out.print("Digite su año de nacimiento");
        an= teclado.nextInt();
        edad= ac-an;
        System.out.print("Digite su estado civil, S: Soltero, C: Casado, V: Viudo ");
        civil= teclado.next().charAt(0);
        System.out.print("Su nombre es:  "+nom+"\n");
        if(sexo=='F'){
            System.out.print("Es de sexo femenino" +"\n");
        }
        if(sexo=='M'){
            System.out.print("Es de sexo masculino" +"\n");
        }
        if(edad>=18){
            System.out.print("Es mayor de edad" +"\n");
        }
        if(edad<=18){
            System.out.print("Es menor de edad" +"\n");
        }
        if(civil=='S'){
            System.out.print("Su estado civil es soltero" +"\n");
        }
        if(civil=='C'){
            System.out.print("Su estado civil es casado" +"\n");
        }
        if(civil=='V'){
            System.out.print("Su estado civil es viudo" +"\n");
        }
    }
}
