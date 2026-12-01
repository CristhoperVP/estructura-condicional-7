package ejercicio.n2.trabajo.pkg7;

import java.util.Scanner;

public class EjercicioN2Trabajo7 {

    public static void main(String[] args) {
    
        Scanner entrada = new
Scanner (System.in);
        
        int numero1, numero2;
        
        System.out.println("ingresa el primer numero:");
        numero1 = entrada.nextInt();
        
        System.out.println("ingresa el segundo numero:");
        numero2 = entrada.nextInt();
        
        if (numero1 > numero2) {
            System.out.println("el primer numero mayor");
            
        } else if (numero2 > numero1) {
            System.out.println("el segundo numero mayor");
            
        }else{
              System.out.println("los dos numeros son iguales");
    
    
    
        }
    }  
}
