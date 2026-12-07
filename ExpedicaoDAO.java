import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ExpedicaoDAO {
	private static final String URL = "jdbc:mysql://localhost:3306/golden_axe";
	private static final String USER = "root";
	private static final String PASSWORD = "admin";
	
	public Connection conectar() throws SQLException{
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
	
	public void salvarResultado(String guerreiro, int pontuacao, String resultado) {
		String sql = "INSERT INTO expedicoes (guerreiro, pontuacao, resultado) VALUES (?, ?, ?)";
		
		try (Connection conn = conectar();
			PreparedStatement stmt = conn.prepareStatement(sql)){
			
			stmt.setString(1, guerreiro);
			stmt.setInt(2, pontuacao);
			stmt.setString(3, resultado);
			stmt.executeUpdate();
			System.out.println("-> Salvo no banco de dados com sucesso!");
			
		}catch(SQLException e) {
			System.err.println("Erro ao salvar no banco: " + e.getMessage());
		}
	}
	
	public void exibirRanking() {
		String sql = "SELECT id, guerreiro, pontuacao, resultado FROM expedicoes ORDER BY pontuacao DESC";
		
		System.out.println("\n================ RANKING DAS EXPEDIÇÕES ================");
        System.out.printf("%-4s | %-20s | %-10s | %-30s%n", "ID", "Guerreiro", "Pontuação", "Resultado");
        System.out.println("------------------------------------------------------------------------");
        
        try (Connection conn = conectar();
        	Statement stmt = conn.createStatement();
        	ResultSet rs = stmt.executeQuery(sql)){
        	
        	while (rs.next()) {
        		System.out.printf("%-4d | %-20s | %-10d | %-30s%n",
        				rs.getInt("id"),
        				rs.getString("guerreiro"),
        				rs.getInt("pontuacao"),
        				rs.getString("resultado"));
        		
        	} 
        } catch(SQLException e) {
        	System.err.println("Erro ao consultar ranking: " + e.getMessage());
        }
        	
	}
}
