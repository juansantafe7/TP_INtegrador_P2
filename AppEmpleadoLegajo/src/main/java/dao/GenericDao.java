/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.util.List;

public interface GenericDao<T> {
  T create(T t) throws Exception;
  T create(T t, Connection external) throws Exception;

  T read(long id) throws Exception;
  List<T> readAll() throws Exception;

  T update(T t) throws Exception;
  T update(T t, Connection external) throws Exception;

  boolean logicalDelete(long id) throws Exception;
  boolean logicalDelete(long id, Connection external) throws Exception;
}