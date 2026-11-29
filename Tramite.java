public class Tramite {
    int folio;
    String nombrePersona;
    String tipoTramite; // "Licencia de conducir", "Permiso para negocio", "Pago de predial"
    String estatus;     // "Atendido" o "Pendiente"

    Tramite izquierdo;
    Tramite derecho;

    public Tramite(int folio, String nombrePersona, String tipoTramite, String estatus) {
        this.folio = folio;
        this.nombrePersona = nombrePersona;
        this.tipoTramite = tipoTramite;
        this.estatus = estatus;
        this.izquierdo = null;
        this.derecho = null;
    }

    @Override
    public String toString() {
        return "Folio: " + folio + 
               " | Nombre: " + nombrePersona + 
               " | Tipo: " + tipoTramite + 
               " | Estatus: " + estatus;
    }
}