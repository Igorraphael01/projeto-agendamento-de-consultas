package BANCO;

import CLASSES.Agenda;
import java.sql.Connection;
import java.sql.PreparedStatement;import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

import javax.swing.JOptionPane;


public class AgendaDAO{

    private Agenda mapear(ResultSet rs) throws SQLException {
        Agenda agenda = new Agenda();
        agenda.setCpfP(rs.getString("cpf_paciente"));
        agenda.setNomeP(rs.getString("nome_paciente"));
        agenda.setCrm(rs.getString("crm_medico"));
        agenda.setNomeM(rs.getString("nome_medico"));

        java.sql.Date sqlDate = rs.getDate("data");
        if (sqlDate != null) {
            agenda.setData(new java.util.Date(sqlDate.getTime()));
        }


        JOptionPane.showMessageDialog(null, rs.getString("horario"));       
        agenda.setHorario(rs.getString("horario"));
        agenda.setSala(rs.getString("sala"));
        return agenda;
    }

    public void salvar(Agenda agenda) {
        Connection conexao = Conexao.getConexao();
        String sql = "INSERT INTO agenda (cpf_paciente, nome_paciente, crm_medico, nome_medico, data, horario, sala) VALUES(?, ?, ?, ?, ?, ?, ?)";
        
        try(PreparedStatement stmt = conexao.prepareStatement(sql)){
            
            stmt.setString(1, agenda.getCpfP());
            stmt.setString(2, agenda.getNomeP());
            stmt.setString(3, agenda.getCrm());
            stmt.setString(4, agenda.getNomeM());
            java.util.Date utilDate = agenda.getData();
            stmt.setDate(5, new java.sql.Date(utilDate.getTime()));
            stmt.setString(6, agenda.getHorario());
            stmt.setString(7, agenda.getSala());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar agendamento: " + e.getMessage(), e);
        } finally {
            try {
                Conexao.fecharConexao(conexao);
            } catch (Exception ex) {
                System.err.println("Erro ao fechar conexão no salvar: " + ex.getMessage());
            }
        }
    }

    public Agenda pesquisar(String cpfP, String crm) {
        Connection conexao = Conexao.getConexao();
        String sql = "SELECT * FROM agenda WHERE cpf_paciente = ? AND crm_medico = ?";
        Agenda agenda = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpfP);
            stmt.setString(2, crm);
            // stmt.setDate(3, new java.sql.Date(data.getTime())); 
            // stmt.setString(4, horario);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    agenda = new Agenda();
                    
                    // agenda.setCpfP(rs.getString("cpf_paciente"));
                    // agenda.setNomeP(rs.getString("nome_paciente"));
                    // agenda.setCrm(rs.getString("crm_medico"));
                    // agenda.setNomeM(rs.getString("nome_medico"));

                    // Date sqlDate = rs.getDate("data");
                    // agenda.setData(new java.util.Date(sqlDate.getTime()));

                    // String horario = rs.getString("horario");
                    // JOptionPane.showMessageDialog(null, horario);
                    // agenda.setTeste(rs.getString("nome_medico"));
                    // agenda.setSala(rs.getString("sala"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao pesquisar agendamento: " + e.getMessage(), e);
        } finally {
            Conexao.fecharConexao(conexao);
        }
        return agenda;
    }

    public void alterar(Agenda agenda) {
        Connection conexao = Conexao.getConexao();

        String sql = "UPDATE agenda SET sala = ?, nome_paciente = ?, nome_medico = ? " +
                     "WHERE cpf_paciente = ? AND crm_medico = ? AND data = ? AND horario = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            
            // Novos valores (SET)
            stmt.setString(1, agenda.getSala());
            stmt.setString(2, agenda.getNomeP());
            stmt.setString(3, agenda.getNomeM());

            // Chaves primárias (WHERE)
            stmt.setString(4, agenda.getCpfP());
            stmt.setString(5, agenda.getCrm());
            java.util.Date utilDate = agenda.getData();
            stmt.setDate(6, new java.sql.Date(utilDate.getTime()));
            stmt.setString(7, agenda.getHorario());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar agendamento: " + e.getMessage(), e);
        } finally {
            Conexao.fecharConexao(conexao);
        }
    }

    public void excluir(String cpfP, String crm, java.util.Date data, String horario) {
        Connection conexao = Conexao.getConexao();
        String sql = "DELETE FROM agenda WHERE cpf_paciente = ? AND crm_medico = ? AND data = ? AND horario = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpfP);
            stmt.setString(2, crm);
            stmt.setDate(3, new java.sql.Date(data.getTime()));
            stmt.setString(4, horario);

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir agendamento: " + e.getMessage(), e);
        } finally {
            Conexao.fecharConexao(conexao);
        }
    }

    public Agenda buscarPrimeiroPorCpfECrm(String cpf, String crm) {
        Connection conexao = Conexao.getConexao();
        
        String sql = "SELECT * FROM agenda WHERE cpf_paciente = ? AND crm_medico = ? ORDER BY data DESC, horario DESC LIMIT 1";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            stmt.setString(2, crm);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar agendamento: " + e.getMessage(), e);
        } finally {
            Conexao.fecharConexao(conexao);
        }
        return null; // Nenhum agendamento encontrado
    }
}