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
public class clase6 {
    public static void main(String[]args){
    int serie=10,octual=0,siguiente=1,anterior=1;
    Scanner teclado = new Scanner(System.in);
    System.out.print(+octual);
    for(int i =0; i<serie; i++){
    System.out.print(+siguiente);
    siguiente=octual+anterior;
    octual=anterior;
    anterior=siguiente;
    }
    }
}
