using System;

class ejemplo6{
    static void Main(String[]args){
        int[] valores={1,2,3,4,5};
        int suma = 0;
        for(int i=0; i<valores.Length; i++){
        suma=suma+valores[i];
        }
        Console.WriteLine("La suna es:"+suma);
    }
}
