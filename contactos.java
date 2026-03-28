/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package programa_6_1;

/**
 *
 * @author User
 */
import java.util.HashMap;
import java.util.Scanner;
public class contactos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        HashMap<String, String> contactos = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Mostrar contactos");
            System.out.println("3. Buscar contacto");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese numero: ");
                    String numero = sc.nextLine();
                    contactos.put(nombre, numero);
                    System.out.println("Contacto agregado.");
                    break;

                case 2:
                    System.out.println("\nLista de contactos:");
                    if (contactos.isEmpty()) {
                        System.out.println("No hay contactos.");
                    } else {
                        for (String key : contactos.keySet()) {
                            System.out.println(key + " : " + contactos.get(key));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese nombre a buscar: ");
                    String buscar = sc.nextLine();
                    if (contactos.containsKey(buscar)) {
                        System.out.println("Numero: " + contactos.get(buscar));
                    } else {
                        System.out.println("Contacto no encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese nombre a eliminar: ");
                    String eliminar = sc.nextLine();
                    if (contactos.containsKey(eliminar)) {
                        contactos.remove(eliminar);
                        System.out.println("Contacto eliminado.");
                    } else {
                        System.out.println("No existe ese contacto.");
                    }
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}
    

