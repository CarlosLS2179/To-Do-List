package org.control;

import org.model.Tarea;
import org.ui.ToDoAppGUI;

import java.time.LocalDate;
import java.util.ArrayList;

public class AppLauncher {

    public static void main(String[] args) {

        ArrayList<Tarea> tareas = new ArrayList<>();
        tareas.add(new Tarea("Migrar app a Swing", LocalDate.now().plusDays(2)));
        tareas.add(new Tarea("Guardar en archivo", LocalDate.now().plusDays(5)));

        new ToDoAppGUI(tareas).setVisible(true);
    }
}
