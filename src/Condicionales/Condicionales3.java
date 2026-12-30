import javax.swing.JOptionPane;

public class Condicionales3 {
    public static void main(String[] args) {
        char letra;

        letra = JOptionPane.showInputDialog("Digita una letra").charAt(0);

        if (Character.isUpperCase(letra)) {
            JOptionPane.showInternalMessageDialog(null, "Es una letra mayuscula");
        } else {
            JOptionPane.showInternalMessageDialog(null, "Es una letra minuscula");
        }
    }
}