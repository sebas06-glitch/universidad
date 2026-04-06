using System;
using System.Collection.Generic;
class banco{
    static void Main(String[]args){
        Queue<string>miCola=new Queue<string>();
        boo1 continuar = true;
        while(continuar){
        Console.WriteLine("Bienvenido al menu");
        Console.WriteLine("1.Añadir nuevo nombre a la lista \n 2.Mostrar nombres en la lista \n 3.Mostrar el nombre de la primera persona de la fila \n 4.Eliminar nombre de la lista atendido \n 5.Mostrar las personas atendidas \n 6.Salir");
        Console.WriteLine("Elige una opcion");
        String opc= Console.ReadLine();
        if(opc==1){
            Console.WriteLine("Inserte el nombre de la persona: ");
            String nombre = Console.ReadLine;
            miCola.Enqueue(nombre);
            Console.WriteLine("Ha sido añadido a la lista con exito: "+nombre);
            }
        else if(opc==2){
            if(miCola.Count>0){
                Console.WriteLine("La cantidad de personas en fila es: ");
                foreach(string persona in miCola)
                {
                    Console.WriteLine(persona);
                }
            }
        }
        }
    }
}