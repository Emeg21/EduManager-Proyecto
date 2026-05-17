package com.example.edumanager;

//Clase para almacenar los datos de cada asignatura
public class DatosAsignatura {

    String nombre;
    String docente;
    String descripcion;

    //CONSTRUCTOR
    public DatosAsignatura(String nombre, String docente, String descripcion) {
        this.nombre = nombre;
        this.docente = docente;
        this.descripcion = descripcion;
    }

    //GETTERS
    public String getNombre() {
        return nombre;
    }
    public String getDocente() {
        return docente;
    }
    public String getDescripcion() {
        return descripcion;
    }
}