package BANCO;
 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
 
public class LoginDAO {
   
    public boolean autenticar(String usuario, String senha) {
        String sql = "SELECT * FROM login WHERE usuario = ? AND senha = ?";
       
        try (Connection conexao = Conexao.getConexao();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
           
            stmt.setString(1, usuario);
            stmt.setString(2, senha);
 
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return true; 
                }
            }
 
        } catch (SQLException e) {
            e.printStackTrace();
        }
       
        return false; 
    }
 
    public boolean cadastrar(String usuario, String senha) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cadastrar'");
    }
}