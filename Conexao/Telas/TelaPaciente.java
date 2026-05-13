package Telas;
import BANCO.PacienteDAO;
import CLASSES.Paciente;
import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
 
 
 
public class TelaPaciente {
    private JTextField txtnome, txtdataNascimento, txtcpf, txtendereco, txttelefone, txtemail;
    private JLabel lbltitulo, lblnome, lblgenero, lblidade, lblendereco, lbltelefone, lblemail, lblcpf ;
    private JComboBox<String> cbgenero;
    private JButton btnNovo, btncancelar, btnsalvar, btnpesquisar, btnalterar, btnexcluir, btnInicio, btnPaciente, btnAgendar, btnSair, btnMedico;
    private boolean modoAlteracao = false;
 
    JFrame tela = new JFrame("Conecta Saúde");
 
  public void Habilitar(){
        txtnome.setEnabled(true);
        txtcpf.setEnabled(true);
        txtendereco.setEnabled(true);
        txttelefone.setEnabled(true);
        txtemail.setEnabled(true);
        txtdataNascimento.setEnabled(true);
        cbgenero.setEnabled(true);
       
    }
 
    private void HabilitarParaEdicao() { 
        txtnome.setEnabled(true);
        txtendereco.setEnabled(true);
        txttelefone.setEnabled(true);
        txtemail.setEnabled(true);
        txtdataNascimento.setEnabled(true);
        cbgenero.setEnabled(true);
    }
 
    private boolean ValidarCampos() {
        String nome = txtnome.getText();
        String cpf = txtcpf.getText();
        String telefone = txttelefone.getText();
        String email = txtemail.getText();
        String endereco = txtendereco.getText();
        int genero = cbgenero.getSelectedIndex();
   
     Date nascimento = null;
    try {
        SimpleDateFormat formatoData = new SimpleDateFormat("dd/MM/yyyy");
        formatoData.setLenient(false);
        nascimento = formatoData.parse(txtdataNascimento.getText());
    } catch (ParseException e) {
       
    }
   
    if (nome.isEmpty() || cpf.isEmpty() || telefone.isEmpty()
        || email.isEmpty() || endereco.isEmpty() || nascimento == null || genero == 0) {
       
        JOptionPane.showMessageDialog(tela, "TODOS os campos são obrigatórios. Verifique o formato da data (dd/MM/yyyy).");
        return false;
    }
    return true;
}
 
 
public void LimparCampos() {
 
    txtnome.setText("");
    txtendereco.setText("");
    txtdataNascimento.setText("");
    txtcpf.setText("");
    txttelefone.setText("");
    txtemail.setText("");
    cbgenero.setSelectedIndex(0);
   
 
}
private PacienteDAO pacienteDAO;
 
public void inicio() {
 
    txtnome.setEnabled(false);          
    cbgenero.setEnabled(false);                      
    txtdataNascimento.setEnabled(false);                                            
    txtcpf.setEnabled(true);            
    txtendereco.setEnabled(false);                        
    txttelefone.setEnabled(false);                      
    txtemail.setEnabled(false);
   
    btnsalvar.setEnabled(false);
    btncancelar.setEnabled(false);                  
    btnNovo.setEnabled(true);
    btnpesquisar.setEnabled(true);
    btnalterar.setEnabled(false);
    btnexcluir.setEnabled(false);
    LimparCampos();
 
}
 
    @SuppressWarnings("Convert2Lambda")    
    public TelaPaciente() {    
    pacienteDAO = new PacienteDAO();
    tela.setSize(700, 700);
    tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    tela.setResizable(false);
    tela.setLayout(new GridBagLayout());
    GridBagConstraints gbc = new GridBagConstraints();
 
    gbc.insets = new Insets(5, 5, 5, 5);
    gbc.anchor = GridBagConstraints.WEST;
    gbc.fill = GridBagConstraints.NONE;
 
    int linha = 0;
 
    // TITULO
    gbc.gridwidth = 5;
    gbc.gridx = 0;
    lbltitulo = new JLabel("Cadastro de Pacientes");
    lbltitulo.setFont(new Font("Arial", Font.BOLD, 30));
    tela.add(lbltitulo, gbc);
 
    linha++;
 
    // NOME
    gbc.gridwidth = 1;
    gbc.gridx = 0;
    gbc.gridy = linha;
    lblnome = new JLabel("Nome:");
    tela.add(lblnome, gbc);
   
    txtnome = new JTextField(15);
    gbc.gridx = 1;
    tela.add(txtnome, gbc);
   
    linha++;        
   
    // CPF
    gbc.gridx = 0;
    gbc.gridy = linha;    
    lblcpf = new JLabel("CPF:");
    tela.add(lblcpf, gbc);
    txtcpf = new JTextField(9);
    gbc.gridx = 1;
    tela.add(txtcpf, gbc);
 
    linha++;
   
   
    // IDADE
    gbc.gridx = 0;
    gbc.gridy = linha;  
    lblidade = new JLabel("Data de Nascimento:");
    tela.add(lblidade, gbc);
    txtdataNascimento = new JTextField(10);
    gbc.gridx = 1;
    tela.add(txtdataNascimento, gbc);
   
    linha++;        
   
    // GENERO
    gbc.gridx = 0;
    gbc.gridy = linha;
    lblgenero = new JLabel("Gênero:");
    tela.add(lblgenero, gbc);
    cbgenero = new JComboBox<>(new String[]{"Selecione", "Masculino", "Feminino", "Outros"});
    gbc.gridx = 1;
    tela.add(cbgenero, gbc);
 
    linha++;        
 
    // TELEFONE
    gbc.gridx = 0;
    gbc.gridy = linha;  
    lbltelefone = new JLabel("Telefone:");
    tela.add(lbltelefone, gbc);
    txttelefone = new JTextField(9);
    gbc.gridx = 1;
    tela.add(txttelefone, gbc);
 
    linha++;
 
    // EMAIL
    gbc.gridx = 0;
    gbc.gridy = linha;      
    lblemail = new JLabel("E-mail:");
    tela.add(lblemail, gbc);
    txtemail = new JTextField(20);
    gbc.gridx = 1;
    tela.add(txtemail, gbc);
 
    linha++;    
 
    // ENDEREÇO
    gbc.gridx = 0;
    gbc.gridy = linha;      
    lblendereco = new JLabel("Endereço:");
    tela.add(lblendereco, gbc);
    txtendereco = new JTextField(20);
    gbc.gridx = 1;
    tela.add(txtendereco, gbc);
 
    linha++;        
 
 
   
JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
 
    btnNovo = new JButton("Novo");
    btnNovo.setBackground(Color.BLACK);
    btnNovo.setForeground(Color.WHITE);
    painelAcoes.add(btnNovo);
 
    btnsalvar = new JButton("Salvar");
    btnsalvar.setBackground(Color.BLACK);
    btnsalvar.setForeground(Color.WHITE);
    painelAcoes.add(btnsalvar);
 
    btncancelar = new JButton("Cancelar");
    btncancelar.setBackground(Color.BLACK);
    btncancelar.setForeground(Color.WHITE);
    painelAcoes.add(btncancelar);
 
    btnpesquisar = new JButton("Pesquisar");
    btnpesquisar.setBackground(Color.BLACK);
    btnpesquisar.setForeground(Color.WHITE);
    painelAcoes.add(btnpesquisar);
 
    btnalterar = new JButton("Alterar");
    btnalterar.setBackground(Color.BLACK);
    btnalterar.setForeground(Color.WHITE);
    painelAcoes.add(btnalterar);
 
    btnexcluir = new JButton("Excluir");
    btnexcluir.setBackground(Color.BLACK);
    btnexcluir.setForeground(Color.WHITE);
    painelAcoes.add(btnexcluir);
 
    gbc.gridx = 0;
    gbc.gridy = linha;
    gbc.gridwidth = 5;
    gbc.anchor = GridBagConstraints.CENTER;
    tela.add(painelAcoes, gbc);
    linha++;
 
JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
 
    btnInicio = new JButton("Tela Inicial");
    btnInicio.setBackground(new Color(49,153,151));
    btnInicio.setForeground(Color.WHITE);
    painelBotoes.add(btnInicio);
 
    btnMedico = new JButton("Médico");
    btnMedico.setBackground(new Color(49,153,151));
    btnMedico.setForeground(Color.WHITE);
    painelBotoes.add(btnMedico);
 
    btnPaciente = new JButton("Paciente");
    btnPaciente.setBackground(new Color(49,153,151));
    btnPaciente.setForeground(Color.BLACK);
    painelBotoes.add(btnPaciente);
    btnPaciente.setEnabled(false);
 
    btnAgendar = new JButton("Agendamento");
    btnAgendar.setBackground(new Color(49,153,151));
    btnAgendar.setForeground(Color.WHITE);
    painelBotoes.add(btnAgendar);
 
    btnSair = new JButton("Sair");
    btnSair.setBackground(new Color(49,153,151));
    btnSair.setForeground(Color.WHITE);
    painelBotoes.add(btnSair);
 
    linha++;
    gbc.gridx = 0;
    gbc.gridy = linha;
    gbc.gridwidth = 5;
    gbc.anchor = GridBagConstraints.CENTER;
    tela.add(painelBotoes, gbc);
 
    inicio();
 
    btnNovo.addActionListener(new ActionListener() {
 
    @Override
        public void actionPerformed(ActionEvent e) {
            modoAlteracao = false; // Garante que é um novo cadastro
            Habilitar();
            btnNovo.setEnabled(false);
            btncancelar.setEnabled(true);
            btnsalvar.setEnabled(true);
            btnalterar.setEnabled(false);
            btnpesquisar.setEnabled(false);
            btnexcluir.setEnabled(false);
        LimparCampos();
        }
 
    });
 
    btnsalvar.addActionListener(new ActionListener() {
    @Override
        public void actionPerformed(ActionEvent e) {
            if (!ValidarCampos()) {
            return; // Sai se a validação falhar
        }

        if (modoAlteracao) {
            int confirmacao = JOptionPane.showConfirmDialog(tela, "Tem certeza que deseja alterar os dados deste paciente?", "Confirmar Alteração", JOptionPane.YES_NO_OPTION);
                if (confirmacao != JOptionPane.YES_OPTION) {
                return;
                }
            }
 
        try {
            Paciente paciente = new Paciente();
            paciente.setCpf(txtcpf.getText());
            paciente.setNome(txtnome.getText());
 
            SimpleDateFormat formatoData = new SimpleDateFormat("dd/MM/yyyy");
            Date dataNascimento = formatoData.parse(txtdataNascimento.getText());
            paciente.setDataNascimento(dataNascimento);
 
            int pegargenero = cbgenero.getSelectedIndex();
            if(pegargenero == 1){
            paciente.setGenero("Masculino");
            } else if (pegargenero == 2){
                paciente.setGenero("Feminino");
            } else if(pegargenero == 3) {
                paciente.setGenero("Outros");
            } else {
                paciente.setGenero("");
            }
 
            paciente.setTelefone(txttelefone.getText());
            paciente.setEmail(txtemail.getText());
            paciente.setEndereco(txtendereco.getText());
 
            if (modoAlteracao) {
                pacienteDAO.alterar(paciente);
                JOptionPane.showMessageDialog(tela, "Paciente alterado com sucesso!");
            } else {
                pacienteDAO.salvar(paciente);
                JOptionPane.showMessageDialog(tela, "Salvo com sucesso!");
            }
 
            LimparCampos();
            inicio();
            } catch (Exception ex) {
            JOptionPane.showMessageDialog(tela, "Erro ao salvar/alterar: " + ex.getMessage());
            }
        }
    });
 
    btncancelar.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            inicio();
        }
    });
   
    btnpesquisar.addActionListener(new ActionListener() {
        @Override
        @SuppressWarnings({"CallToPrintStackTrace", "UseSpecificCatch"})
        public void actionPerformed(ActionEvent e) {
            String cpf = txtcpf.getText().trim();
 
            if (cpf.isEmpty()) {
                JOptionPane.showMessageDialog(tela, "Por favor, digite o CPF para pesquisar.");
                return;
            }
       
            try {
                Paciente pacienteEncontrado = pacienteDAO.buscarPorCpf(cpf);
 
            if (pacienteEncontrado != null) {
                txtnome.setText(pacienteEncontrado.getNome());
                txtdataNascimento.setText(new SimpleDateFormat("dd/MM/yyyy").format(pacienteEncontrado.getDataNascimento()));
                txtendereco.setText(pacienteEncontrado.getEndereco());
                txttelefone.setText(pacienteEncontrado.getTelefone());
                txtemail.setText(pacienteEncontrado.getEmail());
 
            // Preenche Gênero
                String genero = pacienteEncontrado.getGenero();
                if ("Masculino".equalsIgnoreCase(genero)) {
                    cbgenero.setSelectedIndex(1);
                 } else if ("Feminino".equalsIgnoreCase(genero)) {
                    cbgenero.setSelectedIndex(2);
                } else if ("Outros".equalsIgnoreCase(genero)) {
                    cbgenero.setSelectedIndex(3);
                } else {
                    cbgenero.setSelectedIndex(0);
                }
       
                txtnome.setEnabled(false);
                txtdataNascimento.setEnabled(false);
                txtendereco.setEnabled(false);
                txttelefone.setEnabled(false);
                txtemail.setEnabled(false);
                cbgenero.setEnabled(false);
                txtcpf.setEnabled(true);
 
                 btnNovo.setEnabled(false);
                 btncancelar.setEnabled(true);
                 btnsalvar.setEnabled(false); 
                 btnpesquisar.setEnabled(true);
                 btnalterar.setEnabled(true); 
                 btnexcluir.setEnabled(true);
 
            } else {
                JOptionPane.showMessageDialog(tela, "Paciente com CPF " + cpf + " não encontrado.");
                LimparCampos();
                inicio();
                txtcpf.setText(cpf);
            }
 
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(tela, "Erro ao pesquisar: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    });
 
    btnalterar.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            modoAlteracao = true;

            HabilitarParaEdicao();
            txtcpf.setEnabled(false); 
 
            btnsalvar.setEnabled(true); 
            btnNovo.setEnabled(false);
            btnalterar.setEnabled(false); 
            btnpesquisar.setEnabled(false);
            btnexcluir.setEnabled(false);
        }  
    });
 
    btnexcluir.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String cpf = txtcpf.getText().trim();
 
            int confirmacao = JOptionPane.showConfirmDialog(tela, "ATENÇÃO: Deseja realmente excluir o paciente com CPF " + cpf + "?", "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
 
            if (confirmacao == JOptionPane.YES_OPTION) {
                try {
                    pacienteDAO.excluir(cpf);
 
                    JOptionPane.showMessageDialog(tela, "Paciente excluído com sucesso!");
                    LimparCampos();
                    inicio(); 
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(tela, "Erro ao excluir: " + ex.getMessage());
                }
            }
        }
    });
 
 
    btnAgendar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tela.dispose();
                new TelaAgenda();
            }
        });
 
     btnPaciente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tela.dispose();
                new TelaPaciente();
            }
        });
 
    btnMedico.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tela.dispose();
                new TelaMedico();
            }
        });
 
    btnInicio.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tela.dispose();
                new TelaInicial();
            }
        });
 
    btnSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tela.dispose();
                new TelaLogin();
            }
        });
        tela.setVisible(true);
   
    }
 
}

