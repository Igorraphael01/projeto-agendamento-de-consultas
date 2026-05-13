package CLASSES;
 
import java.util.Date;
 
public class Agenda {
    private String cpfPaciente;
    private String nomeP;
    private String crm;
    private String nomeM;
    private Date data;
    private String horario;
    private String sala;
 
    public Agenda() {
    }
 
    public Agenda(String cpfPaciente, String nomeP, String crm, String nomeM, Date data, String horario, String sala) {
        this.cpfPaciente = cpfPaciente;
        this.nomeP = nomeP;
        this.crm = crm;
        this.nomeM = nomeM;
        this.data = data;
        this.horario = horario;
        this.sala = sala;
    }
 
    // Getters e Setters
    // __________________CPF PACIENTE_______________________
 
    public String getCpfP() {
        return cpfPaciente;
    }
 
    public void setCpfP(String cpfPaciente) {
        this.cpfPaciente = cpfPaciente;
    }
 
    // __________________NOME PACIENTE_______________________
    public String getNomeP() {
        return nomeP;
    }
 
    public void setNomeP(String nomeP) {
        this.nomeP = nomeP;
    }
 
        // __________________CRM______________________
 
    public String getCrm() {
        return crm;
    }
 
    public void setCrm(String crm) {
        this.crm = crm;
    }
 
    // __________________NOME MEDICO_______________________
    public String getNomeM() {
        return nomeM;
    }
 
    public void setNomeM(String nomeM) {
        this.nomeM = nomeM;
    }
 
    // ________________DATA________________________
    public Date getData() {
        return data;
    }
 
    public void setData(Date data) {
        this.data = data;
    }
 
    // ________________HORARIO________________________
    public String getHorario() {
        return horario;
    }
 
    public void setHorario(String horario) {
        this.horario = horario;
    }
 
    // ________________SALA________________________
    public String getSala() {
        return sala;
    }
 
    public void setSala(String sala) {
        this.sala = sala;
    }



}