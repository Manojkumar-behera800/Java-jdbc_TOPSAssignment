package Gymjdbc;

public class GymConnectionInfo {

    public static final String USER = "root";

    public static final String PASSWORD = "your_mysql_password";

    public static String buildUrl(String host, int port, String database) {

        return "jdbc:mysql://" + host + ":" + port + "/" + database;
    }
}

