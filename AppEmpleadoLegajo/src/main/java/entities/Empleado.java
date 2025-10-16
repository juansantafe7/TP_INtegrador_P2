/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.time.LocalDate;

public class Empleado {
  private Long id;
  private boolean eliminado;
  private String nombre;
  private String apellido;
  private String dni;      // UNIQUE
  private String email;
  private LocalDate fechaIngreso;
  private String area;
  // Relación 1→1 unidireccional: Empleado referencia a Legajo
  private Legajo legajo;

  public Empleado() {}
  public Empleado(Long id, boolean eliminado, String nombre, String apellido, String dni,
                  String email, LocalDate fechaIngreso, String area, Legajo legajo) {
    this.id = id; this.eliminado = eliminado; this.nombre = nombre; this.apellido = apellido;
    this.dni = dni; this.email = email; this.fechaIngreso = fechaIngreso; this.area = area;
    this.legajo = legajo;
  }
  // getters/setters + toString()
  // ...

    public Long getId() {
        return id;
    }

    public boolean isEliminado() {
        return eliminado;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDni() {
        return dni;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public String getArea() {
        return area;
    }

    public Legajo getLegajo() {
        return legajo;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEliminado(boolean eliminado) {
        this.eliminado = eliminado;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public void setLegajo(Legajo legajo) {
        this.legajo = legajo;
    }

    @Override
    public String toString() {
        return "Empleado{" + "id=" + id + ", eliminado=" + eliminado + ", nombre=" + nombre + ", apellido=" + apellido + ", dni=" + dni + ", email=" + email + ", fechaIngreso=" + fechaIngreso + ", area=" + area + ", legajo=" + legajo + '}';
    }


}