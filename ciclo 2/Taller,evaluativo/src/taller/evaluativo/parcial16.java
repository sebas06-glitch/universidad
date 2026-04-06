
package taller.evaluativo;

import javax.swing.JOptionPane;


public class parcial16 {
    public static void main(String[] args) {
        NewClass obj = new NewClass();
        while(true){
            int op;
            op = Integer.parseInt(JOptionPane.showInputDialog(null,"Bienvenido, seleccione una opcion"+"\n"+"1. Agregar un libro"+"\n"+"2. Info Libro"+"\n"+"3. Libros almacenados"+"\n"+"4. Eliminar libros"+"\n"+"5. Salir"));
            if(op==1){
                              
            } else if (op==2){
                JOptionPane.showMessageDialog(null, "Los libros disponibles son "+"\n"+"1. Pepe "+",el autor es Tusi "+",el ISBN es 123 "+"\n"+"2. Tilin "+",el autor es Bareta "+",el ISBN es 456 "+"\n"+"3. Cacao "+",el autor es Blon "+",el ISBN es 789 ");
            } else if (op==3){
                obj.listalibros();
            }else if (op==4){
                obj.quitarlibro();
            }else if (op==5){
                break;
            }
        }
    }
}
