import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArbolTramites arbol = new ArbolTramites();
        int opcion = 0;

        do {
            System.out.println("\n--- SISTEMA DE GESTIÓN DE TRÁMITES GUBERNAMENTALES ---");
            System.out.println("1. Insertar nuevo trámite");
            System.out.println("2. Consultar estado de un trámite por folio");
            System.out.println("3. Visualizar únicamente trámites de 'Licencia de conducir'");
            System.out.println("4. Mostrar todos los trámites (Ordenados por folio)");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar el búfer de línea

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese el número de folio (único): ");
                        int folio = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Ingrese el nombre de la persona: ");
                        String nombre = scanner.nextLine();

                        System.out.println("Seleccione el tipo de trámite:");
                        System.out.println("  1. Licencia de conducir");
                        System.out.println("  2. Permiso para negocio");
                        System.out.println("  3. Pago de predial");
                        System.out.print("Opción: ");
                        int tipoOp = scanner.nextInt();
                        scanner.nextLine();
                        
                        String tipo = "Otro";
                        if (tipoOp == 1) tipo = "Licencia de conducir";
                        else if (tipoOp == 2) tipo = "Permiso para negocio";
                        else if (tipoOp == 3) tipo = "Pago de predial";

                        System.out.println("Seleccione el estatus:");
                        System.out.println("  1. Pendiente");
                        System.out.println("  2. Atendido");
                        System.out.print("Opción: ");
                        int estatusOp = scanner.nextInt();
                        scanner.nextLine();
                        
                        String estatus = (estatusOp == 2) ? "Atendido" : "Pendiente";

                        arbol.insertar(folio, nombre, tipo, estatus);
                        System.out.println("✅ Trámite registrado exitosamente.");
                        break;

                    case 2:
                        System.out.print("Ingrese el folio del trámite a consultar: ");
                        int folioBuscar = scanner.nextInt();
                        scanner.nextLine();

                        Tramite encontrado = arbol.buscarPorFolio(folioBuscar);
                        if (encontrado != null) {
                            System.out.println("\n--- DETALLE DEL TRÁMITE ---");
                            System.out.println(encontrado);
                        } else {
                            System.out.println("❌ No se encontró ningún trámite con el folio: " + folioBuscar);
                        }
                        break;

                    case 3:
                        System.out.println("\n--- TRÁMITES DE LICENCIA DE CONDUCIR ---");
                        arbol.mostrarLicenciasConducir();
                        break;

                    case 4:
                        System.out.println("\n--- TODOS LOS TRÁMITES (POR FOLIO) ---");
                        arbol.mostrarTodosInOrden();
                        break;

                    case 5:
                        System.out.println("¡Saliendo de la simulación!");
                        break;

                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } else {
                System.out.println("Por favor, ingrese un número válido.");
                scanner.next();
            }
        } while (opcion != 5);

        scanner.close();
    }
}