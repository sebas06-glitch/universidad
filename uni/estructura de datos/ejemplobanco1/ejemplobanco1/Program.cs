using System;
using System.Collections.Generic;
class ejemplobanco1{
    static void Main (String [] args){
        Queue<string> miCola = new Queue<string>();
        List <string> personat = new List <string>();
        bool continuar = true;
        while (continuar)
        { 
        Console.WriteLine("Bienvenido al menu");
        Console.WriteLine("1.Añadir nuevo nombre a la lista \n 2.Mostrar nombres en la lista \n 3.Mostrar el nombre de la primera persona de la fila \n 4.Eliminar nombre de la lista atendido \n 5.Mostrar las personas atendidas");
        Console.Write("Elige una opcion ");
        String opc = Console.ReadLine();
        if (opc=="1")
        {
        Console.WriteLine("Inserte el nombre de la persona: ");
        String nombre = Console.ReadLine();
        miCola.Enqueue(nombre);
        Console.WriteLine("Ha sido añadido a la lista con exito: "+nombre);
        }
        else if (opc=="2")
        {
            if (miCola.Count > 0)
            {
                Console.WriteLine("La cantidad de personas en fila es: ");
                foreach (string persona in miCola)
                {
                    Console.WriteLine(persona);
                }
            }
             else
             {
                Console.WriteLine("No hay personas en la fila");
             }
            }
        else if (opc=="3")
        {
            if (miCola.Count > 0)
            {
                Console.WriteLine("La primera persona en la fila es: " + miCola.Peek());
            }
            else
             {
                Console.WriteLine("No hay personas en la fila");
             }
        }
        else if (opc =="4")
        {
            if (miCola.Count > 0)
            {
                string atendido = miCola.Dequeue();
                personat.Add(atendido);
                Console.WriteLine("La persona fue atendida y eliminada de la lista: "+atendido);
            }
            else
            {
                Console.WriteLine ("Ya se ha atendido a todas las personas");
            }
        }
        else if (opc =="5")
        {
            if(personat.Count>0)
            {
                Console.WriteLine("Personas atendidas: ");
                foreach (string persona in personat)
                    Console.WriteLine(persona);
            }
            else
            {
                Console.WriteLine ("No se ha atendido a ninguna persona ");
            }
        }
        
        }    
    }
}