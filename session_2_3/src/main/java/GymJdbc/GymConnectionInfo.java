package GymJdbc;

public class GymConnectionInfo {

    public static final String USER = "root";
    public static final String PASSWORD = "your_password";

    public static String buildUrl(String host, int port, String dbName) {

        return "jdbc:mysql://" + host + ":" + port + "/" + dbName
                + "?allowPublicKeyRetrieval=true&useSSL=false";
    }
}

