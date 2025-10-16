/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import entities.Empleado;
import entities.Legajo;
import service.EmpleadoService;

import java.time.LocalDate;
import java.util.Scanner;

public class AppMenu {

  private final EmpleadoService service = new EmpleadoService();
  private final Scanner sc = new Scanner(System.in);

  public void run() {
    String op;
    do {
      System.out.println("""
        ===== MENÚ EMPLEADOS =====
        1) Alta Empleado + Legajo
        2) Listar Empleados
        3) Buscar por DNI
        4) Ver por ID
        5) Actualizar Empleado
        6) Baja lógica
        X) Salir
        """);
      System.out.print("Opción: ");
      op = sc.nextLine().trim().toUpperCase();

      try {
        switch (op) {
          case "1" -> altaCompuesta();
          case "2" -> listar();
          case "3" -> buscarPorDni();
          case "4" -> verPorId();
          case "5" -> actualizar();
          case "6" -> baja();
          case "X" -> System.out.println("Hasta luego!");
          default -> System.out.println("Opción inválida");
        }
      } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
      }
    } while (!"X".equals(op));
  }

  private void altaCompuesta() throws Exception {
    Empleado e = new Empleado();
    System.out.print("Nombre: "); e.setNombre(sc.nextLine());
    System.out.print("Apellido: "); e.setApellido(sc.nextLine());
    System.out.print("DNI: "); e.setDni(sc.nextLine());
    System.out.print("Email: "); e.setEmail(sc.nextLine());
    System.out.print("Fecha ingreso (YYYY-MM-DD o vacío): ");
    String fi = sc.nextLine();
    e.setFechaIngreso(fi.isBlank() ? null : LocalDate.parse(fi));
    System.out.print("Área: "); e.setArea(sc.nextLine());

    Legajo l = new Legajo();
    System.out.print("Nro Legajo: "); l.setNroLegajo(sc.nextLine());
    System.out.print("Categoría: "); l.setCategoria(sc.nextLine());
    System.out.print("Estado (ACTIVO/INACTIVO): "); 
    l.setEstado(Legajo.Estado.valueOf(sc.nextLine().trim().toUpperCase()));
    System.out.print("Fecha alta (YYYY-MM-DD o vacío): ");
    String fa = sc.nextLine();
    l.setFechaAlta(fa.isBlank() ? null : LocalDate.parse(fa));
    System.out.print("Observaciones: "); l.setObservaciones(sc.nextLine());

    e.setLegajo(l);
    service.altaEmpleadoConLegajo(e);
    System.out.println("✓ Empleado y Legajo creados.");
  }

  private void listar() throws Exception {
    for (Empleado e : service.listar()) {
      System.out.println(e);
    }
  }

  private void buscarPorDni() throws Exception {
    System.out.print("DNI: ");
    var e = service.buscarPorDni(sc.nextLine());
    System.out.println(e != null ? e : "No encontrado");
  }

  private void verPorId() throws Exception {
    System.out.print("ID: ");
    long id = Long.parseLong(sc.nextLine());
    var e = service.obtenerPorId(id);
    System.out.println(e != null ? e : "No encontrado");
  }

  private void actualizar() throws Exception {
    System.out.print("ID empleado: ");
    long id = Long.parseLong(sc.nextLine());
    var e = service.obtenerPorId(id);
    if (e == null) { System.out.println("No existe"); return; }

    System.out.print("Nuevo email (enter para dejar igual): ");
    String email = sc.nextLine();
    if (!email.isBlank()) e.setEmail(email);

    System.out.print("Nueva área (enter para dejar igual): ");
    String area = sc.nextLine();
    if (!area.isBlank()) e.setArea(area);

    service.actualizarEmpleado(e);
    System.out.println("✓ Actualizado");
  }

  private void baja() throws Exception {
    System.out.print("ID empleado: ");
    long id = Long.parseLong(sc.nextLine());
    boolean ok = service.bajaLogicaEmpleado(id);
    System.out.println(ok ? "✓ Baja lógica aplicada" : "No se pudo aplicar baja");
  }

  public static void main(String[] args) {
    new AppMenu().run();
  }
}