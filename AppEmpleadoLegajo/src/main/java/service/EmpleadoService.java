/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;


import config.DatabaseConnection;
import dao.EmpleadoDao;
import dao.LegajoDao;
import entities.Empleado;
import entities.Legajo;

import java.sql.Connection;

public class EmpleadoService {
  private final EmpleadoDao empleadoDao = new EmpleadoDao();
  private final LegajoDao legajoDao = new LegajoDao();

  private void validarEmpleado(Empleado e) {
    if (e == null) throw new IllegalArgumentException("Empleado requerido");
    if (e.getNombre()==null || e.getNombre().isBlank()) throw new IllegalArgumentException("Nombre requerido");
    if (e.getApellido()==null || e.getApellido().isBlank()) throw new IllegalArgumentException("Apellido requerido");
    if (e.getDni()==null || e.getDni().isBlank()) throw new IllegalArgumentException("DNI requerido");
  }

  private void validarLegajo(Legajo l) {
    if (l == null) throw new IllegalArgumentException("Legajo requerido");
    if (l.getNroLegajo()==null || l.getNroLegajo().isBlank()) throw new IllegalArgumentException("Nro de legajo requerido");
    if (l.getEstado()==null) throw new IllegalArgumentException("Estado requerido");
  }

  /** Operación compuesta: crear Empleado + Legajo y vincularlos (commit/rollback). */
  public Empleado altaEmpleadoConLegajo(Empleado e) throws Exception {
    validarEmpleado(e);
    validarLegajo(e.getLegajo());

    try (Connection c = DatabaseConnection.getConnection()) {
      try {
        c.setAutoCommit(false);

        // 1) Crear empleado
        empleadoDao.create(e, c);

        // 2) Crear legajo
        Legajo l = e.getLegajo();
        legajoDao.create(l, c);

        // 3) Regla 1→1: asegurar que el empleado no tenga otro legajo
        if (legajoDao.existeParaEmpleado(e.getId(), c)) {
          throw new IllegalStateException("El empleado ya posee un legajo");
        }

        // 4) Vincular legajo con empleado
        legajoDao.vincularALEmpleado(l.getId(), e.getId(), c);

        c.commit();
        return e;
      } catch (Exception ex) {
        c.rollback();
        throw ex;
      } finally {
        c.setAutoCommit(true);
      }
    }
  }

  public Empleado actualizarEmpleado(Empleado e) throws Exception {
    validarEmpleado(e);
    return empleadoDao.update(e);
  }

  public boolean bajaLogicaEmpleado(long id) throws Exception {
    return empleadoDao.logicalDelete(id);
  }

  public Empleado obtenerPorId(long id) throws Exception {
    return empleadoDao.read(id);
  }

  public java.util.List<Empleado> listar() throws Exception {
    return empleadoDao.readAll();
  }

  public Empleado buscarPorDni(String dni) throws Exception {
    return empleadoDao.readByDni(dni);
  }

}