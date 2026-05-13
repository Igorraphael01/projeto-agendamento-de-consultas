package CLASSES;
 
import java.util.Date;
 
public class Paciente {
    private String cpf;
    private String nome;
    private java.util.Date dataNascimento;
    private String genero;
    private String telefone;
    private String email;
    private String endereco;
 
    public Paciente() {
    }
 
    public Paciente(String cpf, String nome, Date dataNascimento, String genero, String telefone, String email, String endereco) {
        this.cpf = cpf;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.genero = genero;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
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
 
    public void setDataNascimento(java.util.Date dataNascimento) {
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
}