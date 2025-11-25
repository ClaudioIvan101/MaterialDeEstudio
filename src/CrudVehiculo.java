import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class CrudVehiculo {
    private static final ArrayList<Vehiculo> flota = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);
    public void menu() {
        int opcion;
        do {
            mostrarMenu();
            while (!sc.hasNextInt()) { System.out.println("Ingresá un número válido."); sc.next(); }
            opcion = sc.nextInt(); sc.nextLine();
            switch (opcion) {
                case 1 -> crearVehiculo();
                case 2 -> listarVehiculos();
                case 3 -> modificarVehiculo();
                case 4 -> eliminarVehiculo();
                case 5 -> {
                    System.out.println("Patente a buscar: ");
                    String patente = sc.nextLine().trim().toUpperCase();
                    Vehiculo encontrado = buscarRecursivoPorPatente(flota, patente, 0);
                    if (encontrado != null) {
                        System.out.println("Vehículo encontrado: " + encontrado);
                    } else {
                        System.out.println("Vehículo no encontrado.");
                    }
                }
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }
    public void mostrarMenu() {
        System.out.println("\n===== Taller Mecánico – CRUD Vehículos =====");
        System.out.println("1) Crear vehículo");
        System.out.println("2) Listar vehículos");
        System.out.println("3) Modificar vehículo (kilometraje)");
        System.out.println("4) Eliminar vehículo por patente");
        System.out.println("5) Recursividad (buscar y contar)");
        System.out.println("0) Salir");
        System.out.print("Elegí una opción: ");
    }

    // Crear
    public void crearVehiculo() {
        try {
            System.out.println("Tipo de vehículo (AUTO/MOTO): ");
            String tipo = sc.nextLine().trim().toUpperCase();

            System.out.println("Marca: ");
            String marca = sc.nextLine().trim();

            System.out.println("Modelo: ");
            String modelo = sc.nextLine().trim();

            System.out.println("Patente (ABC123): ");
            String patente = sc.nextLine().trim().toUpperCase();

            // Validación con excepción personalizada
            validarPatente(patente);

            System.out.println("Kilometraje: ");
            double kilometraje = Double.parseDouble(sc.nextLine().trim());

            System.out.println("Año del vehículo: ");
            int año = Integer.parseInt(sc.nextLine().trim());

            // Validación de duplicados usando anyMatch
            if (flota.stream().anyMatch(v -> v.getPatente().equalsIgnoreCase(patente))) {
                System.out.println("Error: Ya existe un vehículo con esa patente.");
                return;
            }

            Vehiculo nuevoVehiculo;

            switch (tipo) {
                case "AUTO":
                    System.out.println("Cantidad de puertas: ");
                    int puertas = Integer.parseInt(sc.nextLine().trim());

                    System.out.println("¿Es automático? (SI/NO): ");
                    String autoResp = sc.nextLine().trim().toUpperCase();
                    boolean esAutomatico = autoResp.equals("SI");

                    nuevoVehiculo = new Auto(marca, modelo, patente, tipo,
                            kilometraje, año, puertas, esAutomatico);
                    break;

                case "MOTO":
                    System.out.println("Cilindrada (ej: 150): ");
                    int cilindrada = Integer.parseInt(sc.nextLine().trim());

                    System.out.println("¿Tiene caja de cambios? (SI/NO): ");
                    String cajaResp = sc.nextLine().trim().toUpperCase();
                    boolean tieneCaja = cajaResp.equals("SI");

                    nuevoVehiculo = new Moto(marca, modelo, patente, tipo,
                            kilometraje, año, cilindrada, tieneCaja);
                    break;

                default:
                    System.out.println("Error: Tipo de vehículo no válido.");
                    return;
            }

            flota.add(nuevoVehiculo);
            System.out.println("Vehículo creado exitosamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error de formato numérico: " + e.getMessage());

        } catch (PatenteInvalidaException e) {
            System.out.println("Error de patente: " + e.getMessage());
        }
    }


    // Listar vehiculos
    public void listarVehiculos() {
        if(flota.isEmpty()) {
            System.out.println("No hay vehículos en la flota.");
        }
        System.out.println("Listado de vehículos: " + flota.size());
        // for-each con lambda
        flota.forEach(v -> System.out.println(" - " + v.toString()));
        // Uso de contains en string
        long autos = flota.stream().filter(v -> v.getTipo().toUpperCase().contains("AUTO"))
                .count();
        System.out.printf("Autos: %d | Otros: %d\n", autos, flota.size() - autos);
    }
    // Modificar (paso por referencia)
    public void modificarVehiculo() {
        System.out.println("Patente del vehículo a modificar: ");
        String patente = sc.nextLine().trim().toUpperCase();
        Optional<Vehiculo> opt = flota.stream().filter(v -> v.getPatente().equalsIgnoreCase(patente))
                .findFirst();
        if(opt.isEmpty()) {
            System.out.println("Vehículo no encontrado.");
            return;
        }
        Vehiculo vehiculo = opt.get();

        System.out.println("Kilómetros a sumar: ");
        int kmASumar = Integer.parseInt(sc.nextLine().trim());
        actualizarKilometraje(vehiculo,kmASumar); // paso por referencia
    }
    private static void actualizarKilometraje(Vehiculo v, int extra) {
        if (extra < 0) {
            System.out.println("No se pueden restar kilómetros.");
        } else if (extra == 0) {
            System.out.println("No hay cambios de kilometraje.");
        } else {
            v.setKilometraje(v.getKilometraje() + extra);
        }
    }
    // Eliminar vehiculo
    public void eliminarVehiculo() {
        System.out.println("Patente del vehículo a eliminar: ");
        String patente = sc.nextLine().trim().toUpperCase();
        boolean removed = flota.removeIf(v -> v.getPatente().equalsIgnoreCase(patente));
        if(removed) {
            System.out.println("Vehículo eliminado.");
        }else {
            System.out.println("Vehículo no encontrado.");
        }
    }
    public Vehiculo buscarRecursivoPorPatente(List<Vehiculo> lista, String pat, int idx) {
        if (lista == null || idx >= lista.size()) return null;
        Vehiculo v = lista.get(idx);
        if (v.getPatente().equalsIgnoreCase(pat)) return v; // equalsIgnoreCase
        return buscarRecursivoPorPatente(lista, pat, idx + 1);
    }
    // Datos de ejemplo
    public void precargarEjemplos() {
        try {
            flota.add(new Moto("Honda", "XR150", "DEF456", "MOTO", 2000, 2020, 150, true));
            Auto auto1 = new Auto("Fiat", "Cronos", "ABC123", "AUTO", 4008, 2021, 4, false);
            Auto auto2 = new Auto("Toyota", "Corolla", "XYZ999", "AUTO", 15000, 2022, 4, true);
            flota.add(auto1);
            flota.add(auto2);
            for (int i = 0; i < 2; i++) {
                if (i == 1) break;
            }
        } catch (PatenteInvalidaException e) {
            System.out.println("Error precargando: " + e.getMessage());
        }
    }
    public void validarPatente(String patente) throws PatenteInvalidaException {
        if (!patente.matches("[A-Z]{3}[0-9]{3}")) {
            throw new PatenteInvalidaException("La patente debe tener formato ABC123.");
        }
    }

}
