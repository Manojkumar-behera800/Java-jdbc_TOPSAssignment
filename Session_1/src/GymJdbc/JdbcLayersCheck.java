package GymJdbc;


import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Enumeration;

public class JdbcLayersCheck {

    public static void main(String[] args) {

        System.out.println("DriverManager: " +
                DriverManager.class.getName());

        System.out.println("Connection: " +
                Connection.class.getName());

        System.out.println("Statement: " +
                Statement.class.getName());

        Enumeration<Driver> drivers =
                DriverManager.getDrivers();

        int count = 0;

        while (drivers.hasMoreElements()) {

            drivers.nextElement();
            count++;
        }

        System.out.println("Registered drivers: " + count);
    }
}

/*
Expected Output (when MySQL Connector/J is added):

DriverManager: java.sql.DriverManager
Connection: java.sql.Connection
Statement: java.sql.Statement
Registered drivers: 1
*/
