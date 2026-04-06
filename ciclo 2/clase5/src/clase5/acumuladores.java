/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clase5;
import javax.swing.JOptionPane;
/**
 *
 * @author USER
 */
public class acumuladores {
    public static void main(String[] args){
     int contador=0, acumulador=0, n=0,a=0;
     a=Integer.parseInt(JOptionPane.showInputDialog(null,"Digite la cantidad de numeros a capturar"));
       while(contador<=a){
           n=Integer.parseInt(JOptionPane.showInputDialog(null,"Digite un numero"));
           acumulador=acumulador+n;
           contador=contador+1;
           JOptionPane.showMessageDialog(null, "El numero capturado es: "+n);
       }
       JOptionPane.showMessageDialog(null,"La suma de numero es: "+acumulador);
    }
    
}
