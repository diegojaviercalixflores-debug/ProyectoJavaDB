/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectojavadb;

import java.util.*;
import java.sql.*;

/**
 *
 * @author Diego Calix
 */
public class ProyectoJavaDB {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Probando conexión a la base de datos de Sql Server ===");

        Connection cn = ConexionDB.getConexion();

        if (cn != null) {
            System.out.println("Estado: Conectado y listo para trabajar");
        } else {
            System.out.println("Error al conectar con la base de datos");
            return;
        }

        PreparedStatement psInsertar = null;
        PreparedStatement psSeleccionar = null;
        PreparedStatement psActualizar = null;
        PreparedStatement psEliminar = null;

        ResultSet rs = null;

        int opcion = 0;

        try {

            do {

                System.out.println("\n==================================");
                System.out.println("       SISTEMA DE ALUMNOS");
                System.out.println("==================================");
                System.out.println("1. Insertar alumno");
                System.out.println("2. Consultar alumnos");
                System.out.println("3. Actualizar alumno");
                System.out.println("4. Eliminar alumno");
                System.out.println("5. Salir");
                System.out.println("==================================");
                System.out.print("Seleccione una opcion: ");

                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {

                    case 1:

                        System.out.println("\n1. Insertando un nuevo alumno");

                        System.out.print("Ingrese el nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Ingrese el correo: ");
                        String correo = sc.nextLine();

                        String sqlInsert = "INSERT INTO Alumnos (nombre, correo) VALUES (?, ?)";

                        psInsertar = cn.prepareStatement(sqlInsert);

                        psInsertar.setString(1, nombre);
                        psInsertar.setString(2, correo);

                        int filasAfectadas = psInsertar.executeUpdate();

                        if (filasAfectadas > 0) {
                            System.out.println("Alumno ingresado exitosamente");
                        }


                        System.out.println("\n2. Consultando la Tabla Alumnos");

                        String sqlSelect = "SELECT id, nombre, correo FROM Alumnos ORDER BY id ASC";

                        psSeleccionar = cn.prepareStatement(sqlSelect);
                        rs = psSeleccionar.executeQuery();

                        System.out.println("\n==============================================");
                        System.out.println("ID    |    Nombre              |    Correo");
                        System.out.println("==============================================");

                        while (rs.next()) {

                            int id = rs.getInt("id");
                            String nombreAlumno = rs.getString("nombre");
                            String correoAlumno = rs.getString("correo");

                            System.out.printf("%-5d | %-20s | %s%n",
                                    id, nombreAlumno, correoAlumno);
                        }

                        rs.close();
                        psSeleccionar.close();
                        psInsertar.close();

                        break;

                    case 2:

                        System.out.println("\n=== CONSULTANDO ALUMNOS ===");

                        String sqlConsulta = "SELECT id, nombre, correo FROM Alumnos ORDER BY id ASC";

                        psSeleccionar = cn.prepareStatement(sqlConsulta);
                        rs = psSeleccionar.executeQuery();

                        System.out.println("\n==============================================");
                        System.out.println("ID    |    Nombre              |    Correo");
                        System.out.println("==============================================");

                        while (rs.next()) {

                            int id = rs.getInt("id");
                            String nombreAlumno = rs.getString("nombre");
                            String correoAlumno = rs.getString("correo");

                            System.out.printf("%-5d | %-20s | %s%n",
                                    id, nombreAlumno, correoAlumno);
                        }

                        rs.close();
                        psSeleccionar.close();

                        break;

                    case 3:

                        System.out.println("\n=== ACTUALIZANDO ALUMNO ===");

                        System.out.print("Ingrese el ID del alumno: ");
                        int idActualizar = Integer.parseInt(sc.nextLine());

                        System.out.print("Ingrese el nuevo nombre: ");
                        String nuevoNombre = sc.nextLine();

                        System.out.print("Ingrese el nuevo correo: ");
                        String nuevoCorreo = sc.nextLine();

                        String sqlActualizar = "UPDATE Alumnos SET nombre = ?, correo = ? WHERE id = ?";

                        psActualizar = cn.prepareStatement(sqlActualizar);

                        psActualizar.setString(1, nuevoNombre);
                        psActualizar.setString(2, nuevoCorreo);
                        psActualizar.setInt(3, idActualizar);

                        int filasActualizadas = psActualizar.executeUpdate();

                        if (filasActualizadas > 0) {
                            System.out.println("Alumno actualizado exitosamente");
                        } else {
                            System.out.println("No se encontro el alumno");
                        }

                        psActualizar.close();

                        break;

                    case 4:

                        System.out.println("\n=== ELIMINANDO ALUMNO ===");

                        System.out.print("Ingrese el ID del alumno: ");
                        int idEliminar = Integer.parseInt(sc.nextLine());

                        String sqlEliminar = "DELETE FROM Alumnos WHERE id = ?";

                        psEliminar = cn.prepareStatement(sqlEliminar);

                        psEliminar.setInt(1, idEliminar);

                        int filasEliminadas = psEliminar.executeUpdate();

                        if (filasEliminadas > 0) {
                            System.out.println("Alumno eliminado exitosamente");
                        } else {
                            System.out.println("No se encontro el alumno");
                        }

                        psEliminar.close();

                        break;

                    case 5:

                        System.out.println("Saliendo del sistema...");

                        break;

                    default:

                        System.out.println("Opcion no valida");

                }

            } while (opcion != 5);

        } catch (SQLException e) {

            System.err.println("Error en la verificacion: " + e.getMessage());

        } catch (NumberFormatException e) {

            System.err.println("Debe ingresar un numero valido");

        } finally {

            ConexionDB.cerrarConexion();
            System.out.println("Conexion cerrada");

        }
    }
}
