package BANCO;
 
import CLASSES.Medico;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
 
public class MedicoDAO {
 
    public void salvar(Medico medico) {
        Connection conexao = Conexao.getConexao();
        String sql = "INSERT INTO medico (crm, nome, especialidade, cpf, telefone, email, endereco, data_nascimento, genero, observacoes, turno) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
       
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, medico.getCrm());
            stmt.setString(2, medico.getNome());
            stmt.setString(3, medico.getEspecialidade());
            stmt.setString(4, medico.getCpf());
            stmt.setString(5, medico.getTelefone());
            stmt.setString(6, medico.getEmail());
            stmt.setString(7, medico.getEndereco());
            java.util.Date utilDate = medico.getDataNascimento();
            stmt.setDate(8, new java.sql.Date(utilDate.getTime()));
            stmt.setString(9, medico.getGenero());
            stmt.setString(10, medico.getObservacoes());
            stmt.setString(11, medico.getTurno());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar usuário: " + e.getMessage(), e);
        } finally {
            Conexao.fecharConexao(conexao);
        }
    }
 
 
      public Medico buscarPorCrm(String crm) {
        Connection conexao = Conexao.getConexao();
        // Certifique-se de que os nomes das colunas (dataNascimento, genero, etc.)
        // correspondem exatamente aos nomes no seu banco de dados.
        String sql = "SELECT crm, nome, especialidade, cpf, telefone, email, endereco, data_nascimento, genero, observacoes, turno FROM medico WHERE crm = ?";
 
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, crm);
 
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Medico medico = new Medico();
                   
                    medico.setCrm(rs.getString("crm"));
                    medico.setNome(rs.getString("nome"));
                   
                    // Converte java.sql.Date para java.util.Date
                    java.sql.Date sqlDate = rs.getDate("data_nascimento");
                    if (sqlDate != null) {
                        medico.setDataNascimento(new java.util.Date(sqlDate.getTime()));
                    }
 
                    medico.setGenero(rs.getString("genero"));
                    medico.setTelefone(rs.getString("telefone"));
                    medico.setEmail(rs.getString("email"));
                    medico.setEndereco(rs.getString("endereco"));
                    medico.setCpf(rs.getString("cpf"));
                    medico.setGenero(rs.getString("genero"));
                    medico.setObservacoes(rs.getString("observacoes"));
                    medico.setTurno(rs.getString("turno"));
                    medico.setDataNascimento(rs.getDate("data_nascimento"));
                     medico.setEspecialidade(rs.getString("especialidade"));
 
                    return medico;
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
    public void alterar(Medico medico) {
        Connection conexao = Conexao.getConexao();
        String sql = "UPDATE medico SET  nome=?, especialidade=?, telefone=?, email=?, endereco=?, data_nascimento=?, genero=?, observacoes=?, turno=?, cpf=? WHERE crm=?";
       
        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
           
            stmt.setString(1, medico.getCrm());
            stmt.setString(2, medico.getNome());
            stmt.setString(3, medico.getEspecialidade());
            stmt.setString(4, medico.getTelefone());
            stmt.setString(5, medico.getEmail());
            stmt.setString(6, medico.getEndereco());
            java.util.Date utilDate = medico.getDataNascimento();
            stmt.setDate(7, new java.sql.Date(utilDate.getTime()));
            stmt.setString(8, medico.getGenero());
            stmt.setString(9, medico.getObservacoes());
            stmt.setString(10, medico.getTurno());
            stmt.setString(11, medico.getCpf());
         
           
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar médico: " + e.getMessage(), e);
        } finally {
            Conexao.fecharConexao(conexao);
        }
    }
   
    public void excluir(String crm) {
        Connection conexao = Conexao.getConexao();
        String sql = "DELETE FROM medico WHERE crm = ?";
       
        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
           
            stmt.setString(1, crm);
 
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir médico: " + e.getMessage(), e);
        } finally {
            Conexao.fecharConexao(conexao);
        }
    }
}
 


 
