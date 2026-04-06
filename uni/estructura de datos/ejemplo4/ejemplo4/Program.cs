using System;
class Ejemplo4{
    static void Main(String[] args){
    int [] numero = new int[5];
    for(int i=0; i <numero.Length;i++){
        numero [i] = i+1;
    }
    for(int i=0; i<numero.Length;i++){
        Console.WriteLine(numero[i]);
    }
    }
}