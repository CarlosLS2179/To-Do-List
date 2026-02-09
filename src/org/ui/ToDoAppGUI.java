package org.ui;

import org.model.Tarea;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ToDoAppGUI  extends JFrame {

    private DefaultListModel<Tarea> model;
    private JList<Tarea> lista;
    private ArrayList<Tarea> tareas;

    public ToDoAppGUI(ArrayList<Tarea> tareas) {
        this.tareas = tareas;

        setTitle("TO-DO List");
        setSize(600,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        // Lista
        model = new DefaultListModel<>();
        for (Tarea t : tareas) {
            model.addElement(t);
        }

        lista = new JList<>(model);
        JScrollPane scrollPane = new JScrollPane(lista);

        // Botones
        JButton btnAdd = new JButton("Añadir");
        JButton btnDelete = new JButton("Eliminar");
        JButton btnComplete = new JButton("Completar");

        JPanel panelButtons = new JPanel();
        panelButtons.add(btnAdd);
        panelButtons.add(btnDelete);
        panelButtons.add(btnComplete);

        // Layout
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(panelButtons, BorderLayout.SOUTH);
    }
}