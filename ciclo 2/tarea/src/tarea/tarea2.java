/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class tarea2 {
    public static void main(String[] args) {
       String ba;
       boolean w=false;
       int a=0, h=0, ht=0, l=0, lt=0, ar=0, art=0, tcana=0;
       double s=0, st=0, j=0, jt=0, cr=0, crt=0, tase=0, civaaseo = 0, taseoiva=0, d=0, dt=0, g=0, gt=0, cer=0, cert=0, totros=0, civaotros=0, totrosiva=0, tsupermercado=0;
       Scanner teclado = new Scanner (System.in);
       System.out.print("Bienvenidos a tienda Juan" +"\n");
       while(w==false){
       System.out.print("Seleccione 1 para ver la canasta familiar, 2 para aseo o 3 para otros");
       a = teclado.nextInt();
       if (a == 1){ 
           System.out.print("Bienvenido a la canasta familiar" +"\n");
           System.out.print("Seleccione la cantidad de productos que desea llevar" +"\n");
           System.out.print("Arroz a 4.000 x unidad" +"\n");
           h = teclado.nextInt();
           ht = h*15000;
           System.out.print("Aceite a 5.000 x lit" +"\n");
           l = teclado.nextInt();
           lt = l*20000;
           System.out.print("Azucar a 3.000 x unidad" +"\n");
           ar = teclado.nextInt();
           art = ar*4000;
           tcana = ht+lt+art;
           System.out.print("Su total comprado fue de" +" " +"$"+tcana  +"\n");
           }
       
       if (a == 2){ 
           System.out.print("Bienvenido aseo" +"\n");
           System.out.print("Seleccione la cantidad de productos que desea llevar" +"\n");
           System.out.print("Blancox a 2.500 x unidad" +"\n");
           s = teclado.nextInt();
           st = s*10000;
           System.out.print("Detergente a 3.000 x unidad" +"\n");
           j = teclado.nextInt();
           jt = j*15000;
           System.out.print("Jabon para manos a 4.000 x unidad" +"\n");
           cr = teclado.nextInt();
           crt = cr*5000;
           tase = crt+jt+st;
           civaaseo = tase*0.12;
           taseoiva=tase+civaaseo;
           System.out.print("Su total comprado sin IVA fue de" +" " +"$"+tase  +"\n");
           System.out.print("Su total comprado con IVA fue de" +" " +"$"+taseoiva  +"\n");
           }
       
       if (a == 3){ 
           System.out.print("Bienvenido a otros" +"\n");
           System.out.print("Seleccione la cantidad de productos que desea llevar" +"\n");
           System.out.print("Todo rico a 2.500 x unidad" +"\n");
           d = teclado.nextInt();
           dt = d*5000;
           System.out.print("Red bull a 3.000 la unidad" +"\n");
           g = teclado.nextInt();
           gt = g*6000;
           System.out.print("Jagermeister a 85.000 la botella" +"\n");
           cer = teclado.nextInt();
           cert = cer*18000;
           totros = crt+jt+st;
           civaotros = totros*0.19;
           totrosiva=totros+civaotros;
           System.out.print("Su total comprado sin IVA fue de" +" " +"$"+totros  +"\n");
           System.out.print("Su total comprado con IVA fue de" +" " +"$"+totrosiva  +"\n");
           }
 
            tsupermercado = totrosiva+taseoiva+tcana;   
        System.out.print("¿Desea salir?(s/n)");
        ba = teclado.next();
        System.out.print("El total de su compra fue de: "+" " +"$"+tsupermercado +"\n");
        if (ba.equals("s")){
            w=true; break;
        }
        else if (ba.equals("n")){
            w=false; 
            } 
        else{
            System.out.print("Opcion invalida" +"\n");
          ba = teclado.next();
          
          
        
      
    

