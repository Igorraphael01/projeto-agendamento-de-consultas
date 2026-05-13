package BANCO;
 
import CLASSES.Paciente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
 
public class PacienteDAO {
 
    public void salvar(Paciente paciente) {
        Connection conexao = Conexao.getConexao();
        String sql = "INSERT INTO paciente  VALUES(?, ?, ?, ?, ?, ?, ?)";
       
        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
           
            stmt.setString(1, paciente.getCpf());
            stmt.setString(2, paciente.getNome());
            java.util.Date utilDate = paciente.getDataNascimento();
            stmt.setDate(3, new java.sql.Date(utilDate.getTime()));
            stmt.setString(4, paciente.getGenero());
            stmt.setString(5, paciente.getTelefone());
            stmt.setString(6, paciente.getEmail());
            stmt.setString(7, paciente.getEndereco());
 
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar usuário: " + e.getMessage(), e);
        } finally {
            Conexao.fecharConexao(conexao);
        }
    }
 
    public Paciente buscarPorCpf(String cpf) {
        Connection conexao = Conexao.getConexao();
        // Certifique-se de que os nomes das colunas (dataNascimento, genero, etc.)
        // correspondem exatamente aos nomes no seu banco de dados.
        String sql = "SELECT cpf, nome, data_nascimento, genero, telefone, email, endereco FROM paciente WHERE cpf = ?";
 
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpf);
 
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Paciente paciente = new Paciente();
                   
                    paciente.setCpf(rs.getString("cpf"));
                    paciente.setNome(rs.getString("nome"));
                   
                    // Converte java.sql.Date para java.util.Date
                    java.sql.Date sqlDate = rs.getDate("data_nascimento");
                    if (sqlDate != null) {
                        paciente.setDataNascimento(new java.util.Date(sqlDate.getTime()));
                    }
 
                    paciente.setGenero(rs.getString("genero"));
                    paciente.setTelefone(rs.getString("telefone"));
                    paciente.setEmail(rs.getString("email"));
                    paciente.setEndereco(rs.getString("endereco"));
 
                    return paciente;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar paciente por CPF: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erro ao buscar paciente: " + e.getMessage(), e);
        } finally {
            Conexao.fecharConexao(conexao);
        }
        return null;
    }
 
    public void alterar(Paciente paciente) {
        Connection conexao = Conexao.getConexao();
        // O UPDATE precisa do WHERE para saber qual registro alterar, usando o CPF como chave.
        String sql = "UPDATE paciente SET nome=?, data_nascimento=?, genero=?, telefone=?, email=?, endereco=? WHERE cpf=?";
       
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
           
            // 1 a 6: Novos valores para os campos
            stmt.setString(1, paciente.getNome());
            java.util.Date utilDate = paciente.getDataNascimento();
            stmt.setDate(2, new java.sql.Date(utilDate.getTime()));
            stmt.setString(3, paciente.getGenero());
            stmt.setString(4, paciente.getTelefone());
            stmt.setString(5, paciente.getEmail());
            stmt.setString(6, paciente.getEndereco());
           
            // 7: A condição WHERE é o CPF
            stmt.setString(7, paciente.getCpf());
 
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar paciente: " + e.getMessage(), e);
        } finally {
            Conexao.fecharConexao(conexao);
        }
    }
 
    public void excluir(String cpf) {
        Connection conexao = Conexao.getConexao();
        String sql = "DELETE FROM paciente WHERE cpf = ?";
       
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
           
            stmt.setString(1, cpf);
 
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir paciente: " + e.getMessage(), e);
        } finally {
            Conexao.fecharConexao(conexao);
        }
    }
}