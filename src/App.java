import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class App {
    public static void main(String[] args) {
        // 1. URL de ligação configurado para o XAMPP padrão (porta 3306)
        String url = "jdbc:mysql://localhost:3306/restaurante_silva";
        String utilizador = "root";
        String senha = ""; 

        System.out.println("A tentar ligar à base de dados do Restaurante Silva...");

        try {
            // 2. Tentar abrir a ligação
            Connection conexao = DriverManager.getConnection(url, utilizador, senha);
            System.out.println("Ligado com sucesso! 🎉\n");

            // 3. Executar a consulta SQL
            String sql = "SELECT * FROM ementa";
            Statement comando = conexao.createStatement();
            ResultSet resultado = comando.executeQuery(sql);

            // 4. Listar os dados vindos do phpMyAdmin
            System.out.println("--- EMENTA DO RESTAURANTE ---");
            while (resultado.next()) {
                String cliente = resultado.getString("nome_cliente");
                String prato = resultado.getString("prato");
                double preco = resultado.getDouble("preco");

              System.out.println(cliente + " escolheu " + prato + " por " + preco + " Euros");
            }
            System.out.println("-----------------------------");

            // 5. Fechar ligação
            conexao.close();

        } catch (Exception e) {
            System.out.println("Erro ao ligar à base de dados: " + e.getMessage());
            e.printStackTrace();
        }
    }
}