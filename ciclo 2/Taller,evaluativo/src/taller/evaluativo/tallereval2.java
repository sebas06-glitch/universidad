/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package taller.evaluativo;

import java.util.Scanner;

public class tallereval2 {
        
    

    public static void main(String[] args){
    double a=0;
    Scanner teclado = new Scanner(System.in);
    System.out.print("Bienvenido a trasport sas"+"\n");
    System.out.print("Digite la cantidad de alumnos que van al viaje");
    a = teclado.nextInt();
    
    if (a>=100){
    System.out.print("El total que se debe pagar es de:"+"$"+a*65+"\n");
    }
    
    else if (a<100&&a>=50){
    System.out.print("El total que se debe pagar es de:"+"$"+a*70+"\n");
    }
    
    else if (a<50&&a>=30){
    System.out.print("El total que se debe pagar es de:"+"$"+a*95+"\n");
    }
    
    else if (a<30&&a>=1){
    System.out.print("El total que se debe pagar es de:"+"$"+4000+"\n");
    }
    
    }  
}
