package util;

import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Recursos {
	private final static String RUTA_ICONO = "/resources/images/iconoo.png";
	private final static String RUTA_IMAGEN_PRINCIPAL = "/resources/images/principal.png";

	private Recursos() {}
    /**
     * Carga una imagen.
     */
    public static ImageIcon cargarIcono(String ruta) {
        URL url = Recursos.class.getResource(ruta);

        if(url == null) {
            System.out.println("Imagen no encontrada: "+ ruta);
            return null;
        }

        return new ImageIcon(url);
    }

    /**
     * Carga una imagen escalada.
     */
    public static ImageIcon cargarIcono(String ruta,int ancho,int alto) {

        ImageIcon icono = cargarIcono(ruta);

        if(icono == null)
            return null;

        Image imagen = icono.getImage().getScaledInstance(ancho,alto,Image.SCALE_SMOOTH);

        return new ImageIcon(imagen);
    }

    /**
     * Aplica icono a una ventana.
     */
    public static void aplicarIconoVentana(JFrame frame,String ruta) {

        ImageIcon icono = cargarIcono(ruta);

        if(icono != null) {
            frame.setIconImage(icono.getImage());
        }
    }

    /**
     * Aplica una imagen a un JLabel.
     */
    public static void aplicarImagen(JLabel label,String ruta) {

        ImageIcon icono =cargarIcono(ruta);

        if(icono != null) {
            label.setIcon(icono);
        }
    }

    /**
     * Aplica una imagen escalada a un JLabel.
     */
    public static void aplicarImagen(JLabel label,String ruta,int ancho,int alto) {

        ImageIcon icono = cargarIcono(ruta,ancho,alto);

        if(icono != null) {
            label.setIcon(icono);
        }
    }
	public static String getRutaIcono() {
		return RUTA_ICONO;
	}
	public static String getRutaImagenPrincipal() {
		return RUTA_IMAGEN_PRINCIPAL;
	}

    
}
