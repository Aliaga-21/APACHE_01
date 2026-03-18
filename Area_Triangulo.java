import java.util.Scanner;
public class Area_Triangulo {
    public static void main(String[] args) {
        Scanner ScanArea= new Scanner(System.in);
        System.out.println("Ingrese la Altura: ");
        int Altura=ScanArea.nextInt();
        System.out.println("Ingrese la Base: ");
        int Base=ScanArea.nextInt();
        int Area = (Base*Altura)/2;
        System.out.println("El area del Triangulo es: "+Area);
        
        
        
        ScanArea.close();
    }
    
}
