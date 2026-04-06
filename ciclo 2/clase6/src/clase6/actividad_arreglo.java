
package clase6;

import java.util.Scanner;


public class actividad_arreglo {
    public static void main(String[]args){
    double suma=0, division=0;
    Scanner teclado = new Scanner(System.in);
    System.out.print("Digite la cantidad de notas ");
    int longitud = teclado.nextInt();
    int[] a= new int[longitud];
    System.out.print("Digite las notas");
    for( int i=0; i<a.length; i++){
        a[i]=teclado.nextInt();
    }
    System.out.print("Las notas son");
    for( int i=0; i<a.length; i++){
    System.out.print(+a[i]);
       suma=suma+a[1];
        division = suma/4;
    }
    System.out.print("La nota final es:"+division);
    }
}
