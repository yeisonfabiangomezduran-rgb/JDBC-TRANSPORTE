package org.example;

import com.mysql.cj.x.protobuf.MysqlxDatatypes;

import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/transportadora";
        String username = "root";
        String password = "1496";

        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            /*

            String insertQuery = "Insert into envios (id_ENVIOS, CLIENTE, CONTACTO, CIUDAD_ORIGEN, CIUDAD_DESTINO) values('4', 'SORAIDA', '734643646', 'BALBOA', 'BARRANQUILLA')";
            int rowsAffected = connection.createStatement().executeUpdate(insertQuery);
            if (rowsAffected > 0) {
                System.out.println(rowsAffected + "rows affected");

                ResultSet resultSet = statement.executeQuery("SELECT * FROM envios");
                while (resultSet.next()) {
                    System.out.println(resultSet.getString("CLIENTE"));
                    System.out.println(resultSet.getString("CIUDAD_DESTINO"));
                    System.out.println(" ");
                }
            }

            String updateQuery = "update envios SET CLIENTE = 'Mario', CONTACTO = '12345678' WHERE id_ENVIOS = 3";
            int rowsUpdated = connection.createStatement().executeUpdate(updateQuery);
            if (rowsUpdated > 0) {
                System.out.println(rowsUpdated + "rows updated");
                ResultSet resultSet = connection.createStatement().executeQuery("SELECT * FROM envios");
                while (resultSet.next()) {
                    System.out.println(resultSet.getString("CLIENTE"));
                    System.out.println(resultSet.getString("CONTACTO"));
                    System.out.println(" ");
                }


            }
*/
           String deleteQuery = "Delete from envios where id_ENVIOS = 3";
            int rowsDelete = connection.createStatement().executeUpdate(deleteQuery);
            if (rowsDelete > 0) {
                System.out.println(rowsDelete + "rows delete");
                ResultSet resultSet = connection.createStatement().executeQuery("SELECT * FROM envios");

                while (resultSet.next()) {
                    System.out.println(resultSet.getString("CLIENTE"));
                    System.out.println(resultSet.getString("CONTACTO"));
                    System.out.println(" ");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}