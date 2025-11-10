package excepciones; // O simplemente "package implementaciones;" si prefieres un solo paquete.

/**
 * TreeException.java
 *
 * Excepción personalizada para errores relacionados con estructuras
 * de arbol.
 *
 * @author mdomitsu (Asumiendo autor original)
 */
public class TreeExceptionn extends RuntimeException {

    /**
     * Crea una nueva instancia de TreeException sin mensaje de detalle.
     */
    public TreeExceptionn() {
    }

    /**
     * Crea una nueva instancia de TreeException con el mensaje
     * de detalle especificado.
     * @param msg El mensaje de detalle.
     */
    public TreeExceptionn(String msg) {
        super(msg);
    }
}