package com.example.model;

public class Student {
    private String matricula;
    private String nombre;
    private String direccion;
    private String colegio;
    private String estado;

    public Student() {
    }

    public Student(String matricula, String nombre, String direccion, String colegio, String estado) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.direccion = direccion;
        this.colegio = colegio;
        this.estado = estado;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getColegio() {
        return colegio;
    }

    public void setColegio(String colegio) {
        this.colegio = colegio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
