package SimpleBank;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {

    private static final String URL_SERVER = "jdbc:mysql://localhost:3306/";
    private static final String USER= "root";
    private static final String PASSWORD="";
    private static final String DB_NAME="simplebank";

    public static Connection conectar() throws SQLException{
        return DriverManager.getConnection(URL_SERVER + DB_NAME, USER, PASSWORD);
    }
            // Método para criar o banco e as tabelas via código
    public static void inicializarBanco() throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL_SERVER, USER, PASSWORD );
             Statement stmt = conn.createStatement()){

            // Cria o banco se não existir
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS "+ DB_NAME);
            // Entra no banco
            stmt.executeUpdate("USE" + DB_NAME);

            // Cria a tabela de usuário/contas
            String sqlTable = "CREATE TABLE IF NOT EXISTS tb_usuarios (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "nome VARCHAR(100) NOT NULL, " +
                    "cpf VARCHAR(14) NOT NULL UNIQUE, " +
                    "senha VARCHAR(20) NOT NULL, " +
                    "saldo DECIMAL(10, 2) DEFAULT 0.00 ";
            stmt.executeUpdate(sqlTable);
        } catch (SQLException e){
            System.out.println("Erro ao inicializar o banco de dados: "+ e.getMessage());
        }
        {

        }
    }

}
