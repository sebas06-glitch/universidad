
package clase5;

/**
 *
 * @author USER
 */
import javax.swing.JOptionPane;
public class Clase5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int op=0;
        op= Integer.parseInt(JOptionpane.showInputDialog(null,"Digite su numero del 1 al 5"));
        switch(op){
            case 1 :JOptionPane.showMessageDialog(null,"Digite el  numero 1");
            break;
            case 2 :JOptionPane.showMessageDialog(null,"DIgiite el numero 2");
            break;
            case 3:JOptionPane.showMessageDialog(null,"DIgiite el numero 3");
            break;
            case 4:JOptionPane.showMessageDialog(null,"DIgiite el numero 4");
            break;
            case 5:JOptionPane.showMessageDialog(null,"DIgiite el numero 5");
            break;
            default: JOptionPane.showMessageDialog(null,"Opcipon no valida");
            break;
        }
    }
    
}
