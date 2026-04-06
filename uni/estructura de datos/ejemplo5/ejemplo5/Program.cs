using System;
class Ejemplo5{
    static void Main(String[] args){
        String[] nombre= new String[5];
        String[] apellido = new String[5];
        for(int i=0; i<5;i++){
            Console.WriteLine("Digite su nombre: ");
            nombre[i] = Console.ReadLine();
            Console.WriteLine("Digite su apellido: ");
            apellido[i] = Console.ReadLine(); 
        }
        for(int i=0; i<5;i++){
            Console.WriteLine("Su nombre es: "+nombre[i]);
            Console.WriteLine("Su apellido es: "+apellido[i]);
        }
    }
}