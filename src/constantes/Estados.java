package constantes;

public class Estados {
	public static final int ACTIVO = 1;
    public static final int INACTIVO = 2;
    
    public static String getEstado(int estado) {
    	String cadena = "";
    	
    	switch(estado) {
	    	case 1: cadena = "ACTIVO"; break;
	    	case 2: cadena = "INACTIVO"; break;
	    	case 3: cadena = "PENDIENTE"; break;
	    	case 4: cadena = "REALIZADO"; break;
	    	default: 
    	}
    	return cadena;
    }
}
