package BANCO;
 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
 
public class Database {
    private static final String url = "jdbc:mysql://localhost:3303/conecta_saude2?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String user = "root";
    private static final String password = "alunolab";
    public static void criarTabelas(){
           String sqlPaciente = "CREATE TABLE paciente (cpf varchar(14) primary key, nome varchar(100) not null, data_nascimento date not null, genero enum('Masculino', 'Feminino','Outro') not null, telefone varchar(20) not null,email varchar(100) not null, endereco varchar(200) not null )";
 
            String sqlMedico = "CREATE TABLE medico (crm varchar(14) primary key, nome varchar(100) not null, data_nascimento date not null, genero enum('Masculino', 'Feminino','Outro') not null, telefone varchar(20) not null,email varchar(100) not null, endereco varchar(200) not null, especialidade varchar(100) not null, cpf varchar(14) not null unique, observacoes varchar(200), turno enum('Manhã', 'Tarde', 'Noite') not null )";
   
            String sqlAgenda = "CREATE TABLE agenda (data date NOT NULL,horario time NOT NULL, cpf_paciente varchar(14) NOT NULL, crm_medico varchar(20) NOT NULL, sala varchar(20) NOT NULL, nome_paciente varchar(100) NOT NULL, nome_medico varchar(100) NOT NULL, PRIMARY KEY (`data`,`horario`,`cpf_paciente`,`crm_medico`), KEY `fk_agenda_paciente` (`cpf_paciente`), KEY `fk_agenda_medico` (`crm_medico`), CONSTRAINT `fk_agenda_medico` FOREIGN KEY (`crm_medico`) REFERENCES `medico` (`crm`),  CONSTRAINT `fk_agenda_paciente` FOREIGN KEY (`cpf_paciente`) REFERENCES `paciente` (`cpf`))";
           
            String sqlLogin = "CREATE TABLE login (usuario varchar(20) primary key, senha varchar(20) unique)";
            try (Connection conn = DriverManager.getConnection(url, user, password) ) {
 
                PreparedStatement pstm = conn.prepareStatement(sqlPaciente);
                pstm.execute(sqlPaciente);
                System.out.println("TABELA PACIENTE CRIADA!");
 
                pstm = conn.prepareStatement(sqlMedico);
                pstm.execute(sqlMedico);
                System.out.println("TABELA MÉDICO CRIADA!");
               
                pstm = conn.prepareStatement(sqlAgenda);
                pstm.execute(sqlAgenda);
                System.out.println("TABELA AGENDA CRIADA!");
 
                pstm = conn.prepareStatement(sqlLogin);
                pstm.execute(sqlLogin);
                System.out.println("TABELA LOGIN CRIADA!");
               
            } catch (Exception e) {
                System.out.println("ERRO: " + e);
            }
   
        }
   
   
        public static void main(String[] args) {
            criarTabelas();
 
    }
}
