/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DatabaseConnection;
import entities.Empleado;
import entities.Legajo;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDao implements GenericDao<Empleado> {

  private Empleado mapRow(ResultSet rs) throws Exception {
    Empleado e = new Empleado();
    e.setId(rs.getLong("e_id"));
    e.setEliminado(rs.getBoolean("e_eliminado"));
    e.setNombre(rs.getString("nombre"));
    e.setApellido(rs.getString("apellido"));
    e.setDni(rs.getString("dni"));
    e.setEmail(rs.getString("email"));
    Date fi = rs.getDate("fecha_ingreso"); 
    e.setFechaIngreso(fi != null ? fi.toLocalDate() : null);
    e.setArea(rs.getString("area"));

    Long legajoId = rs.getLong("l_id");
    if (!rs.wasNull()) {
      Legajo l = new Legajo();
      l.setId(legajoId);
      l.setEliminado(rs.getBoolean("l_eliminado"));
      l.setNroLegajo(rs.getString("nro_legajo"));
      l.setCategoria(rs.getString("categoria"));
      l.setEstado(Legajo.Estado.valueOf(rs.getString("estado")));
      Date fa = rs.getDate("fecha_alta");
      l.setFechaAlta(fa != null ? fa.toLocalDate() : null);
      l.setObservaciones(rs.getString("observaciones"));
      e.setLegajo(l);
    }
    return e;
  }

  private static final String BASE_SELECT = """
    SELECT 
      e.id AS e_id, e.eliminado AS e_eliminado, e.nombre, e.apellido, e.dni, e.email, e.fecha_ingreso, e.area,
      l.id AS l_id, l.eliminado AS l_eliminado, l.nro_legajo, l.categoria, l.estado, l.fecha_alta, l.observaciones
    FROM empleado e
    LEFT JOIN legajo l ON l.empleado_id = e.id AND l.eliminado = 0
    """;

  @Override
  public Empleado create(Empleado e) throws Exception {
    try (Connection c = DatabaseConnection.getConnection()) {
      return create(e, c);
    }
  }

  @Override
  public Empleado create(Empleado e, Connection c) throws Exception {
    String sql = "INSERT INTO empleado (eliminado,nombre,apellido,dni,email,fecha_ingreso,area) VALUES (0,?,?,?,?,?,?)";
    try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      ps.setString(1, e.getNombre());
      ps.setString(2, e.getApellido());
      ps.setString(3, e.getDni());
      ps.setString(4, e.getEmail());
      if (e.getFechaIngreso() != null) ps.setDate(5, Date.valueOf(e.getFechaIngreso())); else ps.setNull(5, Types.DATE);
      ps.setString(6, e.getArea());
      ps.executeUpdate();
      try (ResultSet rs = ps.getGeneratedKeys()) {
        if (rs.next()) e.setId(rs.getLong(1));
      }
    }
    return e;
  }

  @Override
  public Empleado read(long id) throws Exception {
    String sql = BASE_SELECT + " WHERE e.id=? AND e.eliminado=0";
    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setLong(1, id);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) return mapRow(rs);
      }
    }
    return null;
  }

  public Empleado readByDni(String dni) throws Exception {
    String sql = BASE_SELECT + " WHERE e.dni=? AND e.eliminado=0";
    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setString(1, dni);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) return mapRow(rs);
      }
    }
    return null;
  }

  @Override
  public List<Empleado> readAll() throws Exception {
    List<Empleado> out = new ArrayList<>();
    String sql = BASE_SELECT + " WHERE e.eliminado=0 ORDER BY e.id DESC";
    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
      while (rs.next()) out.add(mapRow(rs));
    }
    return out;
  }

  @Override
  public Empleado update(Empleado e) throws Exception {
    try (Connection c = DatabaseConnection.getConnection()) {
      return update(e, c);
    }
  }

  @Override
  public Empleado update(Empleado e, Connection c) throws Exception {
    String sql = "UPDATE empleado SET nombre=?, apellido=?, dni=?, email=?, fecha_ingreso=?, area=? WHERE id=? AND eliminado=0";
    try (PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setString(1, e.getNombre());
      ps.setString(2, e.getApellido());
      ps.setString(3, e.getDni());
      ps.setString(4, e.getEmail());
      if (e.getFechaIngreso()!=null) ps.setDate(5, Date.valueOf(e.getFechaIngreso())); else ps.setNull(5, Types.DATE);
      ps.setString(6, e.getArea());
      ps.setLong(7, e.getId());
      ps.executeUpdate();
    }
    return e;
  }

  @Override
  public boolean logicalDelete(long id) throws Exception {
    try (Connection c = DatabaseConnection.getConnection()) {
      return logicalDelete(id, c);
    }
  }

  @Override
  public boolean logicalDelete(long id, Connection c) throws Exception {
    String sql = "UPDATE empleado SET eliminado=1 WHERE id=?";
    try (PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setLong(1, id);
      return ps.executeUpdate() > 0;
    }
  }
}