package com.example.edumanager;

public class Tarea {

    private String titulo;
    private String descripcion;
    private String fecha;
    private String asignatura;
    private String prioridad;

    // 🔥 estado de la tarea
    private boolean completada;

    public Tarea(String titulo, String descripcion, String fecha,
                 String asignatura, String prioridad, boolean completada) {

        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.asignatura = asignatura;
        this.prioridad = prioridad;
        this.completada = completada;
    }

    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getFecha() { return fecha; }
    public String getAsignatura() { return asignatura; }
    public String getPrioridad() { return prioridad; }

    public boolean isCompletada() { return completada; }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
}