using System;
class parcial1{
    static void Main(String[] args){
        String[] nombre1= new String[1];
        String[] apellido1= new String[1];
        String[] nota1 = new String[1];
        String[] nota2 = new String[1];
        String[] nota3 = new String[1];
        String[] nota4 = new String[1];
        String[] nota5 = new String[1];

        for(int i=0; i<1;i++){
            Console.WriteLine("Digite su nombre: ");
            nombre1[i] = Console.ReadLine();
            Console.WriteLine("Digite su apellido: ");
            apellido1[i] = Console.ReadLine();
            Console.WriteLine("Digite la primera nota: ");
            nota1[i] = Console.ReadLine();
            Console.WriteLine("Digite la segunda nota: ");
            nota2[i] = Console.ReadLine();
            Console.WriteLine("Digite la tercera nota: ");
            nota3[i] = Console.ReadLine();
            Console.WriteLine("Digite la cuarta nota: ");
            nota4[i] = Console.ReadLine();
            Console.WriteLine("Digite la quinta nota: ");
            nota5[i] = Console.ReadLine();
        }
        for(int i=0; i<1;i++){
            Console.WriteLine("Su nombre es: "+nombre1[i]);
            Console.WriteLine("Su apellido es: "+apellido1[i]);
            Console.WriteLine("La primera nota es: "+nota1[i]);
            Console.WriteLine("La segunda nota es: "+nota2[i]);
            Console.WriteLine("La tercera nota es: "+nota3[i]);
            Console.WriteLine("La cuarta nota es:  "+nota4[i]);
            Console.WriteLine("La quinta nota es:  "+nota5[i]);        
        }
    }
}