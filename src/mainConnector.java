import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class mainConnector {

    public static void main(String[] args) throws ClassNotFoundException {

        try {
        	Class.forName("com.mysql.jdbc.Driver");
            Connection connexion = DriverManager.getConnection(
            		
                "jdbc:mysql://localhost:3306/Banque",
                "root",
                
                ""
            );

            System.out.println("Connexion réussie !");

            connexion.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}