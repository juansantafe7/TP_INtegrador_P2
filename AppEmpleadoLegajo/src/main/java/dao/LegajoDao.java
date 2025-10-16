/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DatabaseConnection;
import entities.Legajo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LegajoDao implements GenericDao<Legajo> {

  private Legajo mapRow(ResultSet rs) throws Exception {
    Legajo l = new Legajo();
    l.setId(rs.getLong("id"));
    l.setEliminado(rs.getBoolean("eliminado"));
    l.setNroLegajo(rs.getString("nro_legajo"));
    l.setCategoria(rs.getString("categoria"));
    l.setEstado(Legajo.Estado.valueOf(rs.getString("estado")));
    Date fa = rs.getDate("fecha_alta");
    l.setFechaAlta(fa != null ? fa.toLocalDate() : null);
    l.setObservaciones(rs.getString("observaciones"));
    return l;
  }

  @Override
  public Legajo create(Legajo l) throws Exception {
    try (Connection c = DatabaseConnection.getConnection()) {
      return create(l, c);
    }
  }

  @Override
  public Legajo create(Legajo l, Connection c) throws Exception {
    String sql = "INSERT INTO legajo (eliminado,nro_legajo,categoria,estado,fecha_alta,observaciones,empleado_id) VALUES (0,?,?,?,?,?,?)";
    try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      ps.setString(1, l.getNroLegajo());
      ps.setString(2, l.getCategoria());
      ps.setString(3, l.getEstado().name());
      if (l.getFechaAlta()!=null) ps.setDate(4, Date.valueOf(l.getFechaAlta())); else ps.setNull(4, Types.DATE);
      ps.setString(5, l.getObservaciones());
      // empleado_id se setea desde Service (cuando ya existe Empleado)
      ps.setObject(6, null); // por defecto null, luego UPDATE para asociar
      ps.executeUpdate();
      try (ResultSet rs = ps.getGeneratedKeys()) {
        if (rs.next()) l.setId(rs.getLong(1));
      }
    }
    return l;
  }

  public void vincularALEmpleado(long legajoId, long empleadoId, Connection c) throws Exception {
    String sql = "UPDATE legajo SET empleado_id=? WHERE id=? AND eliminado=0";
    try (PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setLong(1, empleadoId);
      ps.setLong(2, legajoId);
      ps.executeUpdate();
    }
  }

  @Override
  public Legajo read(long id) throws Exception {
    String sql = "SELECT * FROM legajo WHERE id=? AND eliminado=0";
    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setLong(1, id);
      try (ResultSet rs = ps.executeQuery()) { if (rs.next()) return mapRow(rs); }
    }
    return null;
  }

  @Override
  public List<Legajo> readAll() throws Exception {
    List<Legajo> out = new ArrayList<>();
    String sql = "SELECT * FROM legajo WHERE eliminado=0 ORDER BY id DESC";
    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
      while (rs.next()) out.add(mapRow(rs));
    }
    return out;
  }

  @Override
  public Legajo update(Legajo l) throws Exception {
    try (Connection c = DatabaseConnection.getConnection()) {
      return update(l, c);
    }
  }

  @Override
  public Legajo update(Legajo l, Connection c) throws Exception {
    String sql = "UPDATE legajo SET nro_legajo=?, categoria=?, estado=?, fecha_alta=?, observaciones=? WHERE id=? AND eliminado=0";
    try (PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setString(1, l.getNroLegajo());
      ps.setString(2, l.getCategoria());
      ps.setString(3, l.getEstado().name());
      if (l.getFechaAlta()!=null) ps.setDate(4, Date.valueOf(l.getFechaAlta())); else ps.setNull(4, Types.DATE);
      ps.setString(5, l.getObservaciones());
      ps.setLong(6, l.getId());
      ps.executeUpdate();
    }
    return l;
  }

  @Override
  public boolean logicalDelete(long id) throws Exception {
    try (Connection c = DatabaseConnection.getConnection()) {
      return logicalDelete(id, c);
    }
  }

  @Override
  public boolean logicalDelete(long id, Connection c) throws Exception {
    String sql = "UPDATE legajo SET eliminado=1 WHERE id=?";
    try (PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setLong(1, id);
      return ps.executeUpdate() > 0;
    }
  }

  public boolean existeParaEmpleado(long empleadoId, Connection c) throws Exception {
    String sql = "SELECT 1 FROM legajo WHERE empleado_id=? AND eliminado=0";
    try (PreparedStatement ps = c.prepareStatement(sql)) {
      ps.setLong(1, empleadoId);
      try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
    }
  }
}