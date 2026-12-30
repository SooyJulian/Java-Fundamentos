import java.util.Scanner;

import javax.swing.JOptionPane;

public class Condicionales14 {
    public static void main(String[] args) {
        int op;
        double kg;

        op = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Digita una opciòn:\n" + "1.Kg a Lb\n" + "2.Kg a Oz\n" + "3.Kg a st\n" + "4.Salir"));

        switch (op) {
            case 1:
                kg = Double.parseDouble(JOptionPane.showInputDialog("Digota cuantos Kg quieres convertir a Lb:"));
                kg *= 2.2046226;
                JOptionPane.showMessageDialog(null, "LIBRAS:" + kg);
                break;
            case 2:
                kg = Double.parseDouble(JOptionPane.showInputDialog("Digota cuantos Kg quieres convertir a Oz:"));
                kg *= 35.273962;
                JOptionPane.showMessageDialog(null, "ONZAS:" + kg);
                break;
            case 3:
                kg = Double.parseDouble(JOptionPane.showInputDialog("Digota cuantos Kg quieres convertir a St:"));
                kg *= 0.157473;
                JOptionPane.showMessageDialog(null, "STONES:" + kg);
                break;
            case 4:
                JOptionPane.showMessageDialog(null, "HASTA PRONTO");
                break;
            default:
                JOptionPane.showMessageDialog(null, "La opción es incorrecta");
                break;
        }
    }
}