/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConnection {
  private static Properties props;

  static {
    try (InputStream is = DatabaseConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
      props = new Properties();
      props.load(is);
      Class.forName("com.mysql.cj.jdbc.Driver");
    } catch (Exception e) {
      throw new RuntimeException("Error cargando configuración de BD", e);
    }
  }

  public static Connection getConnection() {
    try {
      return DriverManager.getConnection(props.getProperty("db.url"),
                                         props.getProperty("db.user"),
                                         props.getProperty("db.password"));
    } catch (Exception e) {
      throw new RuntimeException("No se pudo conectar a la BD", e);
    }
  }
}