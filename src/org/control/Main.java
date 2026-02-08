package org.control;

import org.model.Tarea;

import java.io.File;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Tarea> listaTareas = new ArrayList<>();

        // Lógica de manejo de archivo de configuración
        File file = new File("Tareas.txt");
        if (file.exists()) {
            try {
                Scanner scFile = new Scanner(file);
                while (scFile.hasNextLine()) {
                    String line = scFile.nextLine();
                    String[] partes = line.split("\\|");
                    String descripcion = partes[0];
                    LocalDate fecha = LocalDate.parse(partes[1]);
                    boolean hecha = Boolean.parseBoolean(partes[2]);

                    Tarea tarea = new Tarea(descripcion, fecha);
                    if (hecha) {
                        tarea.marcarHecha();
                    }
                    listaTareas.add(tarea);
                }
                scFile.close();
            } catch (Exception e) {
                System.out.println("Error al cargar las tareas");
            }
        }



        boolean salir = false;

        // Bucle del programa
        while (!salir) {

            System.out.print("\nMENÚ:\n" + "1. Ver Tareas\n" +
                    "2. Crear Tarea\n" +
                    "3. Eliminar Tarea\n" +
                    "4. Marcar tarea como completada\n" +
                    "5. Salir\n" +
                    "Elija opción (1-5): ");

            int opcion = sc.nextInt();
            sc.nextLine();


            if (opcion < 1 || opcion > 5) {
                System.out.println("Opción no válida.");
            }
            else if (opcion == 1) {
                if (listaTareas.size() != 0) {
                    System.out.println("\nTAREAS:");
                    for (int i = 0; i < listaTareas.size(); i++) {
                        System.out.println((i + 1) + ". " + listaTareas.get(i) + "\n");
                    }
                } else {
                    System.out.println("Sin tareas pendientes.");
                }
            }
            else if (opcion == 2) {

                System.out.println("Describa la tarea: ");
                String descripcion = sc.nextLine();
                System.out.println("Días para completarla: ");
                int dias = sc.nextInt();
                LocalDate fecha= LocalDate.now().plusDays(dias);

                Tarea tarea = new Tarea(descripcion, fecha);

                listaTareas.add(tarea);
            }
            else if (opcion == 3) {
                if (listaTareas.size() != 0) {
                    System.out.println("\nTAREAS:");
                    for (int i = 0; i < listaTareas.size(); i++) {
                        System.out.println((i + 1) + ". " + listaTareas.get(i) + "\n");
                    }
                    System.out.println("Elija tarea a eliminar (1-" + listaTareas.size() + ")");
                    int tareaEliminada = sc.nextInt();
                    sc.nextLine();

                    if (tareaEliminada >= 1 && tareaEliminada <= listaTareas.size()) {
                        listaTareas.remove(tareaEliminada - 1);
                        System.out.println("Tarea eliminada correctamente.");
                    } else {
                        System.out.println("Número de tarea no válido.");
                    }
                }
            }
            else if (opcion == 4) {
                System.out.print("Elija Tarea (1-" + listaTareas.size() + "): ");
                int seleccion = sc.nextInt();
                sc.nextLine();

                if (listaTareas.size() == 0) {
                    System.out.println("No hay tareas para completar.");
                    continue;
                }

                while (seleccion < 1 || seleccion > listaTareas.size()) {
                    System.out.println("Opción no válida");
                    System.out.print("Elija Tarea (1-" + listaTareas.size() + "): ");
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
            else if (opcion == 5) {
                salir = true;
            }
        }

        try (PrintWriter pw = new PrintWriter(new FileWriter("Tareas.txt"))) {
            for (Tarea tarea : listaTareas) {
                pw.println(
                        tarea.getDescription() + "|" +
                                tarea.getFechaLimite() + "|" +
                                tarea.isHecha()
                );
            }
        } catch (IOException e) {
            System.out.println("Error al guardar las tareas");
        }
        sc.close();
    }
}