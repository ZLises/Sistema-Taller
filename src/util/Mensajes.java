package util;

import javax.swing.JOptionPane;

public class Mensajes {
	public static void informacion(String mensaje) {

        JOptionPane.showMessageDialog(
                null,
                mensaje,
                "Información",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void error(String mensaje) {

        JOptionPane.showMessageDialog(
                null,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public static boolean confirmar(String mensaje) {

        int opcion =
                JOptionPane.showConfirmDialog(
                        null,
                        mensaje,
                        "Confirmación",
                        JOptionPane.YES_NO_OPTION
                );

        return opcion ==
                JOptionPane.YES_OPTION;
    }
}
