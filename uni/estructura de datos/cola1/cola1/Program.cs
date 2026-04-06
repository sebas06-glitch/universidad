using System;
using System.Collection.Generic;

class cola1{
    static void Main(String[]args){
        Queue<int>miCola=new Queue<int>();
        //agregar elementos a la cola
        miCola.Enqueue(1);
        miCola.Enqueue(2);
        miCola.Enqueue(3);

        int primerelemento=miCola.Peek();
        Console.WriteLine("El primer elemnto es :"+primerelemento);
        while(miCola.Count>0){
            int elemento=miCola.Dequeue;
            Console.WriteLine(elemento);
        }
    }
}
