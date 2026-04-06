using System;
using System.Collection;

class pila{
    static void Main(String[]args){
        String letra;
        Stack mipila = new Stack();
        mipila.Push("Hola ");
        mipila.Push("Soy una ");
        mipila.Push("Pila ");
        for(int i=0, i<3; i++){
            letra=(String)mipila.Pop();
            Console.WriteLine(letra);

        }

    }
}