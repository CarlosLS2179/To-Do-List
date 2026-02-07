package org.control;

import org.model.Tarea;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Tarea> listaTareas = new ArrayList<>();

        Tarea tarea1 = new Tarea("Poner el lavavajillas", LocalDate.now().plusDays(10000));
        Tarea tarea2 = new Tarea("Limpiar el cuarto", LocalDate.now().plusDays(20000));

        listaTareas.add(tarea1);
        listaTareas.add(tarea2);

        boolean salir = false;
        while (!salir) {

            System.out.println("\nMENÚ:\n" + "1. Ver Tareas\n" +
                    "2. Marcar tarea como completada\n" +
                    "3. Salir\n" +
                    "Elija opción (1-3)");

            int opcion = sc.nextInt();
            sc.nextLine();


            if (opcion < 1 || opcion > 3) {
                System.out.println("Opción no válida");
            }
            else if (opcion == 1) {
                System.out.println("\nTAREAS:");
                for (int i = 0; i < listaTareas.size(); i++) {
                    System.out.println((i + 1) + ". " + listaTareas.get(i) + "\n");
                }
            }
            else if (opcion == 2) {
                System.out.print("Elija Tarea (1-2): ");
                int seleccion = sc.nextInt();
                sc.nextLine();

                while (seleccion < 1 || seleccion > listaTareas.size()) {
                    System.out.println("Opción no válida");
                    System.out.print("Elija Tarea (1-2): ");
                    seleccion = sc.nextInt();
                    sc.nextLine();
                }

                System.out.println(listaTareas.get(seleccion - 1) + "\n" + "¿Completar? Y/N");
                String YesNo = sc.nextLine();
                if (YesNo.equalsIgnoreCase("y")) {
                    listaTareas.get(seleccion - 1).marcarHecha();
                    System.out.println("Tarea completada\n" + listaTareas.get(seleccion - 1) + "\n");
                }

                if (YesNo.equalsIgnoreCase("n")) {
                    System.out.println("");
                }
            }
            else if (opcion == 3) {
                salir = true;
            }
        }

        sc.close();
    }
}