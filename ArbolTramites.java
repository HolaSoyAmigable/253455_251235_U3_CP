public class ArbolTramites {
    private Tramite raiz;

    public ArbolTramites() {
        this.raiz = null;
    }

    // --- 1. INSERTAR TRÁMITE (ORGANIZADO POR FOLIO) ---
    public void insertar(int folio, String nombre, String tipo, String estatus) {
        raiz = insertarRec(raiz, folio, nombre, tipo, estatus);
    }

    private Tramite insertarRec(Tramite actual, int folio, String nombre, String tipo, String estatus) {
        if (actual == null) {
            return new Tramite(folio, nombre, tipo, estatus);
        }

        if (folio < actual.folio) {
            actual.izquierdo = insertarRec(actual.izquierdo, folio, nombre, tipo, estatus);
        } else if (folio > actual.folio) {
            actual.derecho = insertarRec(actual.derecho, folio, nombre, tipo, estatus);
        } else {
            System.out.println("⚠️ El folio " + folio + " ya existe en el sistema.");
        }

        return actual;
    }

    // --- 2. CONSULTAR ESTADO DE UN TRÁMITE ESPECÍFICO ---
    public Tramite buscarPorFolio(int folio) {
        return buscarRec(raiz, folio);
    }

    private Tramite buscarRec(Tramite actual, int folio) {
        if (actual == null) {
            return null;
        }
        if (folio == actual.folio) {
            return actual;
        }
        return folio < actual.folio 
            ? buscarRec(actual.izquierdo, folio) 
            : buscarRec(actual.derecho, folio);
    }

    // --- 3. VISUALIZAR ÚNICAMENTE TRÁMITES DE "LICENCIA DE CONDUCIR" ---
    public void mostrarLicenciasConducir() {
        mostrarLicenciasRec(raiz);
        System.out.println();
    }

    private void mostrarLicenciasRec(Tramite actual) {
        if (actual != null) {
            mostrarLicenciasRec(actual.izquierdo);
            // Comparamos sin importar mayúsculas/minúsculas
            if (actual.tipoTramite.equalsIgnoreCase("Licencia de conducir")) {
                System.out.println(actual);
            }
            mostrarLicenciasRec(actual.derecho);
        }
    }

    // --- EXTRA: MOSTRAR TODOS LOS TRÁMITES EN ORDEN DE FOLIO ---
    public void mostrarTodosInOrden() {
        inOrdenRec(raiz);
        System.out.println();
    }

    private void inOrdenRec(Tramite actual) {
        if (actual != null) {
            inOrdenRec(actual.izquierdo);
            System.out.println(actual);
            inOrdenRec(actual.derecho);
        }
    }
}