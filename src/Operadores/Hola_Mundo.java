import java.util.Scanner;
import javax.swing.JOptionPane;

public class Hola_Mundo {
    public static void main(String[] args) {
        String cadena;
        int entero;
        double decimal;
        char letra;

        cadena= JOptionPane.showInputDialog("Ingrese una cadena de texto: ");
        entero= Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número entero: "));
        decimal= Double.parseDouble(JOptionPane.showInputDialog("Ingrese un número decimal: "));
        letra= JOptionPane.showInputDialog("Ingrese un carácter: ").charAt(0);

        JOptionPane.showMessageDialog(null, "La cadena es: " + cadena);
        JOptionPane.showMessageDialog(null, "El número entero es: " + entero);
        JOptionPane.showMessageDialog(null, "El número decimal es: " + decimal);
        JOptionPane.showMessageDialog(null, "El carácter es: " + letra);
    }
}