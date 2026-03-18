// APLICAR LA MODULARIDAD EN OPERACIONES
import java.util.Scanner;
import Funciones.Funciones;
public class Modularidad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese primer numero");
        double num1=sc.nextDouble();
        System.out.println("Ingrese segundo numero");
        double num2=sc.nextDouble();
        
        
        //INVOCAR LAS FUNCIONES
        
  double sumar=Funciones.sumar(num1, num2);
  double restar=Funciones.restar(num1, num2);
  double multiplicar=Funciones.multiplicar(num1, num2);
  double dividir=Funciones.dividir(num1, num2);
  
        System.out.println("*****RESULTADOS*******");
        System.out.println("la suma es: "+sumar);
        System.out.println("la resta es: "+restar);
        System.out.println("la multiplicacion es: "+multiplicar);
        System.out.println("la division es: "+dividir);
    }
}
