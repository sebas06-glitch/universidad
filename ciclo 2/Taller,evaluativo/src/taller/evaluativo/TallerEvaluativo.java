/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller.evaluativo;

import java.util.Scanner;

public class TallerEvaluativo {



    public static void main(String[] args) {
    int Tipoa=0 ;
    double  centi1=0, centi2=0, kguva1=0,kguva2=0,uvacal1=0, uvacal2=0, totaluva1=0, totaluva2=0, kguvab=0, kguvab2=0, uvabcal=0, uvabcal2=0,totaluvab3=0, totaluvab4=0;
    Scanner teclado = new Scanner (System.in);
    System.out.print("Bienvenido a suber pedro"+"\n");
    System.out.print("Tipo uva A: Exelente calidad"+"\n");
    System.out.print("Tipo uva B: Calidad regular"+"\n");
    System.out.print("Seleccione que calidad de uva desea, A o B"+"\n");
    Tipoa = teclado.next().charAt(0);
    
    if (Tipoa=='A'){
        System.out.print("Uva tipo A"+"\n");
        System.out.print("Si desea uva grande digite G ($8000Kg)"+"\n");
        System.out.print("Si desea uva pequeña digite P ($4000Kg)"+"\n");
        centi1 = teclado.next().charAt(0);
    }
    
    if (centi1=='G'){
        System.out.print("Seleccione la cantigada de Kg que desea llevar"+"\n");
        kguva1 = teclado.nextInt();
        uvacal1 = 8000*kguva1;
        totaluva1 = uvacal1+20;
        System.out.print("Su total comprado fue: "+"$"+totaluva1);
    }
    
    if (centi1=='P'){
        System.out.print("Seleccione la cantigada de Kg que desea llevar"+"\n");
        kguva2 = teclado.nextInt();
        uvacal2 = 4000*kguva1;
        totaluva2 = uvacal2+30;
        System.out.print("Su total comprado fue: "+"$"+totaluva2+"\n");
    }
    
    if (Tipoa=='B'){
        System.out.print("Uva tipo B"+"\n");
        System.out.print("Si desea uva grande digite G ($6000Kg)"+"\n");
        System.out.print("Si desea uva pequeña digite P ($3000Kg)"+"\n");
        centi2 = teclado.next().charAt(0);
    }
    
    if (centi2=='G'){
        System.out.print("Seleccione la cantigada de Kg que desea llevar"+"\n");
        kguvab = teclado.nextInt();
        uvabcal = 6000*kguvab;
        totaluvab3 = uvabcal-30;
        System.out.print("Su total comprado fue: "+"$"+totaluvab3); 
    }
    
    if (centi2=='P'){
        System.out.print("Seleccione la cantigada de Kg que desea llevar"+"\n");
        kguvab2 = teclado.nextInt();
        uvabcal2 = 3000*kguvab;
        totaluvab4 = uvabcal-30;
        System.out.print("Su total comprado fue: "+"$"+totaluvab4+"\n"); 
    }

    
}
}