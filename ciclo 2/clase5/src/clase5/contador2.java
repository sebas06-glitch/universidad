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
public class contador2 {
    public static void main(String[] args){
    int contador=0, c=0;
    String n;
    c= Integer.parseInt(JOptionPane.showInputDialog(null,"Digite la cantidad de nombres"));
    while(contador<2){
        n= JOptionPane.showInputDialog(null,"Digite el nombre");
        contador=contador+1;
        JOptionPane.showMessageDialog(null,"El nombre es: "+n);
    }

    }
}
