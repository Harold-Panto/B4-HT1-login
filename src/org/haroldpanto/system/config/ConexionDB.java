package org.haroldpanto.system.config;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class ConexionDB {

    private static ConexionDB instanciaConexionDB;

    private Connection connection;

    public ConexionDB() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection
                    = DriverManager
                            .getConnection(
                                    "jdbc:mysql://" + Enviroment.LOCATION_SERVICE + "/" + Enviroment.DATA_BASE,
                                    Enviroment.USER,
                                    Enviroment.PASSWORD);

        } catch (ClassNotFoundException classNotFound) {

            System.out.println("Error de clase no encontrada");

        } catch (SQLException sqlException) {

            System.out.println("Error de conexion sql");

        } catch (Exception e) {

            System.out.println("Error padre: " + e.getMessage());

        }

    }

    public static ConexionDB getInstanciaConexionDB() {

        if (instanciaConexionDB == null) {

            instanciaConexionDB = new ConexionDB();

        }

        return instanciaConexionDB;

    }

    public Connection getConnection() {

        return connection;

    }

    public void setConnection(Connection connection) {

        this.connection = connection;

    }

}
