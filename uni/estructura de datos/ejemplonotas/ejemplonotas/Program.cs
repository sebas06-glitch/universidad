using System;
using System.Collections.Generic;
class ejemplonotas{
        static void Main(String[] args)
    {
        Queue<String> miCola = new Queue<String>();
        Console.Write("Digite el nombre del estudiante: ");
        String nomAlumno = Console.ReadLine();
        bool var = true;
        while (var)
        {
            Console.WriteLine("1. Añadir notas");
            Console.WriteLine("2. Mostar notas");
            Console.WriteLine("3. Extraer las notas de cualquier posición de la Cola");
            Console.WriteLine("4. Sacar el Promedio de la Nota");
            Console.WriteLine("5. Imprimir las notas y el promedio");
            Console.WriteLine("6. salir");
            String op = Console.ReadLine();

            if (op == "1")
            {
                Console.WriteLine("Ingrese la nota");
                String nota = Console.ReadLine();
                miCola.Enqueue(nota);
            }
            else if (op == "2")
            {
                Console.WriteLine("Lista de notas:");
                foreach (String notas in miCola)
                {
                    Console.WriteLine(notas);
                }
            }
            else if (op == "3")
            {
                if (miCola.Count > 0)
                {
                    Console.WriteLine("Digite la nota a extraer");
                    String opcionnotas = Console.ReadLine();
                    Console.WriteLine(opcionnotas = miCola.Dequeue());
                }
                else
                {
                    Console.WriteLine("La cola está vacía");
                }
            }
            else if (op == "4")
            {
                int suma = 0;
                foreach(String notaprom in miCola)
                {
                    suma += Convert.ToInt32(notaprom);
                }
                int count = miCola.Count;
                double promedio = (double)suma / count;
                Console.WriteLine("Promedio del estudiante " +promedio);
            }
            else if (op == "5")
            {
                foreach (String notas in miCola)
                {
                    Console.WriteLine(notas);
                }
                int suma = 0;
                foreach(String notaprom in miCola)
                {
                    suma += Convert.ToInt32(notaprom);
                }
                int count = miCola.Count;
                double promedio = (double)suma / count;
                Console.WriteLine("Promedio del estudiante " + nomAlumno + " y su promedio es " + promedio);
            }
            else if (op == "6")
            { 
                var = false;
            }
        }
    }
}   