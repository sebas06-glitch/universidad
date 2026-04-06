
package clase6;
import java.util.Scanner;

public class arreglo3 {
    public static void main(String[]args){
    Scanner teclado = new Scanner(System.in);
    System.out.print("Digite la longitud del arreglo");
    int longitud = teclado.nextInt();
    int[] a= new int[longitud];
    System.out.print("Digite los elementos");
    for( int i=0; i<a.length; i++){
        a[i]=teclado.nextInt();
    }
    System.out.print("Los registros son");
    for( int i=0; i<a.length; i++){
    System.out.print(+a[i]);
    }
    
    }
}
 