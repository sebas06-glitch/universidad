using System;
using System.Collection;

    class pila2{
        static void Main(String[]args){
        Stack<String> libros = new Stack();
        libros.Push ("lirbo 1");
        libros.Push("libro 2");
        libros.Push("libro 3");
        Console.WriteLine("libros");
        Console.WriteLine("El ultimo libro es: "+libros.peek());
        Console.WriteLine("Elimine el ultimo libro: "+libros.Pop());
        Console.WriteLine("libros");

    }
}