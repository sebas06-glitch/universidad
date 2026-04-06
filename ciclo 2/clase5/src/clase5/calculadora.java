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
public class calculadora {
    public static void main(String[] args){
    int op=0, a=0, b=0, c=0;
    op=Integer.parseInt(JOptionPane.showInputDialog(null, "Seleccione una opcion 1. Para suma 2.Para resta 3. Para multiplicacion 4. Para division 5. Para salir"));
    switch(op){
        case 1: JOptionPane.showMessageDialog(null,"Seleciono suma");
         a =Integer.parseInt(JOptionPane.showInputDialog("Digite el primer numero"));
         b =Integer.parseInt(JOptionPane.showInputDialog("Digite el segundo nuemro"));
         c= a+b;
         JOptionPane.showMessageDialog(null,"La suma es: "+c);
         break;
       
        case 2: JOptionPane.showMessageDialog(null,"Seleciono resta");
        a= Integer.parseInt(JOptionPane.showInputDialog("Digite el primer numero"));
        b= Integer.parseInt(JOptionPane.showInputDialog("Digite el segundo numero"));
        c= a-b;
        JOptionPane.showMessageDialog(null,"La resta es: "+c);
        break;
        
        case 3: JOptionPane.showMessageDialog(null, "Seleciono multiplicacion");
        a= Integer.parseInt(JOptionPane.showInputDialog("Digite el primer numero"));
        b= Integer.parseInt(JOptionPane.showInputDialog("Digite el segundo nuemro"));
        c=a*b;
        JOptionPane.showMessageDialog(null, "La multiplicacion es:"+c);
        break;
        
        case 4: JOptionPane.showMessageDialog(null, "Seleciono division");
        a= Integer.parseInt(JOptionPane.showInputDialog("DIgite el primer numero"));
        b= Integer.parseInt(JOptionPane.showInputDialog("Digite el segundo numero"));
        c= a/b;
        JOptionPane.showMessageDialog(null, "La division es: "+c);
        break;
       
        default: JOptionPane.showMessageDialog(null,"salir");
        break;
    }
    
    }
    
}
