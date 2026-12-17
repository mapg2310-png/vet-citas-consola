import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestorCitas gestor = new GestorCitas();
        Scanner sc = new Scanner(System.in);
        gestor.cargar();
        int opcion;

        do {
            System.out.println("\n--- CLINICA VETERINARIA ---");
            System.out.println("1. Anadir cita");gestor.guardar();
            System.out.println("2. Ver todas las citas");
            System.out.println("3. Buscar cita por mascota");
            System.out.println("4. Cancelar cita");gestor.guardar();
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Nombre de la mascota: ");
                    String nombre = sc.nextLine();
                    System.out.print("Tipo de animal: ");
                    String tipo = sc.nextLine();
                    System.out.print("Fecha (dd/mm/aaaa): ");
                    String fecha = sc.nextLine();
                    System.out.print("Motivo: ");
                    String motivo = sc.nextLine();
                    gestor.anadir(new Cita(nombre, tipo, fecha, motivo));
                    System.out.println("Cita anadida.");
                    break;
                case 2:
                    if (gestor.getCitas().isEmpty()) {
                        System.out.println("No hay citas.");
                    } else {
                        for (Cita c : gestor.getCitas()) {
                            System.out.println(c);
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nombre de la mascota: ");
                    Cita encontrada = gestor.buscarPorMascota(sc.nextLine());
                    System.out.println(encontrada != null ? encontrada : "No se encontro ninguna cita.");
                    break;
                case 4:
                    System.out.print("Nombre de la mascota: ");
                    if (gestor.cancelar(sc.nextLine())) {
                        System.out.println("Cita cancelada.");
                    } else {
                        System.out.println("No se encontro ninguna cita.");
                    }
                    break;
                case 0:
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}
