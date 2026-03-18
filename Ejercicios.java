import java.util.Scanner;
public class Ejercicios {
    public static void main(String[] args) {
        //
        Scanner scan = new Scanner(System.in);
        System.out.println("Ingrese el primer numero: ");
        int num1=scan.nextInt();
        System.out.println("Ingrese el segundo numero: ");
        int num2=scan.nextInt();
        int respuesta=num1+num2;
        System.out.println("la suma de los numeros es: "+respuesta);
        
        scan.close();
        
         
    }
}
