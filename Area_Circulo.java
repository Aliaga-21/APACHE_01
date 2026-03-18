import java.util.Scanner;

public class Area_Circulo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Ingrese radio del circulo: ");
        
        // Usamos double para permitir decimales
        double radio = scan.nextDouble(); 
        
        // Fórmula: PI * radio al cuadrado
        double area = Math.PI * Math.pow(radio, 2);
        
        //REDONDEAR A DOS DECIMALES
        double areaRedondeada = Math.round(area*100.0)/100.0;
        System.out.println("El area del Circulo es: " + areaRedondeada);
        
        scan.close();
    }
    
} 