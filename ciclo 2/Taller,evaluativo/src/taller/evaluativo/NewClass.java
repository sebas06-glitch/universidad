
package taller.evaluativo;

import javax.swing.JOptionPane;
public class NewClass {
    String [] titulos = new String[3];
    String [] autores = new String[3];
    String [] isbns = new String[3];
    int cantidadlibros;
    String lista;
    public void biblioteca(){
        cantidadlibros=0;
    }
    
    public void agregarlibros(){
         String titulo = JOptionPane.showInputDialog("Ingrese el título del libro");
         String autor = JOptionPane.showInputDialog("Ingrese el autor del libro");
         String isbn = JOptionPane.showInputDialog("Ingrese el ISBN del libro");
         
         titulos[cantidadlibros] = titulo;
         autores[cantidadlibros] = autor;
         isbns[cantidadlibros] = isbn;
         cantidadlibros++;

         JOptionPane.showMessageDialog(null, "Libro agregado con éxito");
        }
    public void listalibros(){
        for(int i=0; i<cantidadlibros; i++){
           lista += titulos[i]+autores[i]+isbns[i];
           JOptionPane.showMessageDialog(null,"Los libros agregados son "+titulos[i]+autores[i]+isbns[i]);
        }     
    } 
    public void quitarlibro(){
        if (cantidadlibros > 0){
            String isbn = JOptionPane.showInputDialog("Ingrese el ISBN del libro");
            for (int i=0; i< cantidadlibros; i++){
                if (isbns[i].equals(isbn)) {
                for (int j = i; j < cantidadlibros - 1; j++) {
                    titulos[j] = titulos[j + 1];
                    autores[j] = autores[j + 1];
                    isbns[j] = isbns[j + 1];
                }
                cantidadlibros--;
                JOptionPane.showMessageDialog(null, "Libro quitado con éxito");
                return;
            }        
          }           
     }              
}
    
        
}
