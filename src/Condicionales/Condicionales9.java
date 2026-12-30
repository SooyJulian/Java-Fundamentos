import javax.swing.JOptionPane;

public class Condicionales9 {
    public static void main(String[] args) {
        int dia, mes, año;

        dia = Integer.parseInt(JOptionPane.showInputDialog("Digita el dia:"));
        mes = Integer.parseInt(JOptionPane.showInputDialog("Digita el mes:"));
        año = Integer.parseInt(JOptionPane.showInputDialog("Digita el año:"));

        if ((dia > 0) && (dia <= 30)) {
        } else {
            JOptionPane.showMessageDialog(null, "El dia es incorrecto");
        }
        if ((mes > 0) && (mes <= 12)) {
        } else {
            JOptionPane.showMessageDialog(null, "El mes es incorrecto");
        }
        if ((dia > 0) && (dia <= 2026)) {
        } else {
            JOptionPane.showMessageDialog(null, "El año es incorrecto");
        }

        JOptionPane.showMessageDialog(null, "El dia es el: " + dia + " de " + mes + " del " + año);
    }
}