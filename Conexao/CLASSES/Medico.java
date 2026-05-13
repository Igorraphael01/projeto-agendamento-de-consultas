package CLASSES;
 
import java.util.Date;
 
public class Medico {
    private String cpf;
    private String crm;
    private String especialidade;
    private String nome;
    private Date dataNascimento;
    private String observacoes;
    private String genero;
    private String turno;
    private String telefone;
    private String email;
    private String endereco;
 
    public Medico() {
    }
 
    public Medico(String cpf, String nome, Date dataNascimento, String genero, String telefone, String email, String endereco, String crm, String especialidade, String observacoes, String turno) {
        this.cpf = cpf;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.genero = genero;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
        this.crm = crm;
        this.turno = turno;
        this.observacoes = observacoes;
        this.especialidade = especialidade;
    }
 
    // Getters e Setters
    // __________________CPF_______________________
 
    public String getCpf() {
        return cpf;
    }
 
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
 
    // __________________NOME_______________________
    public String getNome() {
        return nome;
    }
 
    public void setNome(String nome) {
        this.nome = nome;
    }
 
    // ________________DATA DE NASCIMENTO________________________
    public Date getDataNascimento() {
        return dataNascimento;
    }
 
    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
 
    // ________________GENERO________________________
    public String getGenero() {
        return genero;
    }
 
    public void setGenero(String genero) {
        this.genero = genero;
    }
 
    // ________________TELEFONE________________________
    public String getTelefone() {
        return telefone;
    }
 
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
 
    // ________________EMAIL________________________
    public String getEmail() {
        return email;
    }
 
    public void setEmail(String email) {
        this.email = email;
    }
 
    // ________________ENDEREÇO________________________
    public String getEndereco() {
        return endereco;
    }
 
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
 
    // ________________CRM________________________
    public String getCrm() {
        return crm;
    }
 
    public void setCrm(String crm) {
        this.crm = crm;
    }
 
    // ________________OBSERVAÇÕES________________________
    public String getObservacoes() {
        return observacoes;
    }
 
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
 
     // ________________TURNO________________________
     public String getTurno() {
        return turno;
    }
 
    public void setTurno(String turno) {
        this.turno = turno;
    }
 
    // ________________ESPECIALIDADE________________________
    public String getEspecialidade() {
        return especialidade;
    }
 
    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }
}
 
