import javax.swing.JOptionPane;

public class Condiciones10 {
    public static void main(String[] args) {
        int dia, mes, a, md = 0;

        dia = Integer.parseInt(JOptionPane.showInputDialog("Digta el dia:"));
        mes = Integer.parseInt(JOptionPane.showInputDialog("Digta el mes:"));
        a = Integer.parseInt(JOptionPane.showInputDialog("Digta el año:"));

        if (dia > 0 && dia <= 31 && mes > 0 && mes <= 12 && a > 0 && a <= 2026) {
            switch (mes) {
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    if (md == 31) {
                        JOptionPane.showMessageDialog(null, "Es correcto");
                    } else {
                        JOptionPane.showMessageDialog(null, "Es incorrecto");
                    }
                    break;
                case 4:
                case 6:
                case 9:
                case 11:

                    if (md == 30) {
                        JOptionPane.showMessageDialog(null, "Es correcto");
                    } else {
                        JOptionPane.showMessageDialog(null, "Es incorrecto");
                    }
                    break;
                case 2:

                    if (md == 28) {
                        JOptionPane.showMessageDialog(null, "La fecha es correcta");
                    } else {
                        JOptionPane.showMessageDialog(null, "La fecha es incorrecta ya que es año bisiesto");
                    }

                default:
                    break;
            }

        } else {
            JOptionPane.showMessageDialog(null, "Algun dato es incorrecto y esta fuera del rango");
        }

    }
}