
package clase6;


public class actividad_18 {
    
    public static void main(String[]args){
    int [] numpar= new int[50];
    int xd=0;
    for(int i=1; i<=100; i++){
        if( i%2==0){
            numpar[xd]=i;
            xd++;
        } 
    }  
     System.out.print("Numeros pares del 1 al 100");
     for(int i = 0;i<numpar.length; i++){
        System.out.print(numpar[i]+" ");
    
    }
    }
}
