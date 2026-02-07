package org.model;

import java.time.LocalDate;

public class Tarea {
    private String description;
    private LocalDate fechaLimite;
    private boolean hecha = false;

    public Tarea(String description, LocalDate fechaLimite) {
        this.description = description;
        this.fechaLimite = fechaLimite;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(LocalDate fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isHecha() {
        return hecha;
    }

    public void setHecha(boolean hecha) {
        this.hecha = hecha;
    }

    public void marcarHecha() {
        hecha = true;
    }

    public String toString() {
        String estado = hecha ? "Completada" : "Incompleta";
        return "Tarea: " + getDescription() +
                " ---Estado: " + estado +
                "---" + "\nFecha límite: " + getFechaLimite();
    }
}
