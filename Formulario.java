import javax.swing.JOptionPane;
public class Formulario {
    public static void main(String[] args) {
        
    String nombre=javax.swing.JOptionPane.showInputDialog("INGRESE SU NOMBRE");
    String edadStr=javax.swing.JOptionPane.showInputDialog("INGRESE SU EDAD");
    int edad=Integer.parseInt(edadStr);
            
    
    javax.swing.JOptionPane.showMessageDialog(null,"Hola "+ nombre +", tu edad es: "+ edad);
    }
    
}
