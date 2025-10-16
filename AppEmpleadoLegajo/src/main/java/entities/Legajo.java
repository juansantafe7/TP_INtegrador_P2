/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.time.LocalDate;

public class Legajo {
  private Long id;
  private boolean eliminado;
  private String nroLegajo;
  private String categoria;
  public enum Estado { ACTIVO, INACTIVO }
  private Estado estado;
  private LocalDate fechaAlta;
  private String observaciones;

  public Legajo() {}
  public Legajo(Long id, boolean eliminado, String nroLegajo, String categoria,
                Estado estado, LocalDate fechaAlta, String observaciones) {
    this.id = id; this.eliminado = eliminado; this.nroLegajo = nroLegajo;
    this.categoria = categoria; this.estado = estado; this.fechaAlta = fechaAlta; this.observaciones = observaciones;
  }
  // getters/setters + toString()
  // ...

    public Long getId() {
        return id;
    }

    public boolean isEliminado() {
        return eliminado;
    }

    public String getNroLegajo() {
        return nroLegajo;
    }

    public String getCategoria() {
        return categoria;
    }

    public Estado getEstado() {
        return estado;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEliminado(boolean eliminado) {
        this.eliminado = eliminado;
    }

    public void setNroLegajo(String nroLegajo) {
        this.nroLegajo = nroLegajo;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public String toString() {
        return "Legajo{" + "id=" + id + ", eliminado=" + eliminado + ", nroLegajo=" + nroLegajo + ", categoria=" + categoria + ", estado=" + estado + ", fechaAlta=" + fechaAlta + ", observaciones=" + observaciones + '}';
    }
  
}