import java.util.ArrayList;
import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
        CrudVehiculo crudVehiculo = new CrudVehiculo();
       crudVehiculo.precargarEjemplos();
        crudVehiculo.mostrarMenu();
        crudVehiculo.menu();
    }
}