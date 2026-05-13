package Telas;
import BANCO.MedicoDAO;
import CLASSES.Medico;
import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
 
public class TelaMedico {
    private JTextField txtNome, txtCRM, txtEspecialidade, txtCPF, txtTelefone, txtEmail, txtEndereco, txtDataNascimento;
    private JTextArea txtObservacoes;
    private JButton btnNovo, btncancelar, btnsalvar, btnalterar, btnpesquisar, btnexcluir, btnAgendar, btnPaciente, btnSair, btnMedico, btnInicio;
    private JComboBox<String> cbGenero, cbTurno;
    private MedicoDAO medicoDAO;
    private boolean modoAlteracao = false;
    private JFrame tela;
   
    void TelaInicio(){
        txtNome.setEnabled(false);
        txtCRM.setEnabled(true);
        txtEspecialidade.setEnabled(false);
        txtCPF.setEnabled(false);
        txtTelefone.setEnabled(false);
        txtEmail.setEnabled(false);
        txtEndereco.setEnabled(false);
        txtDataNascimento.setEnabled(false);
        txtObservacoes.setEnabled(false);
        cbGenero.setEnabled(false);
        cbTurno.setEnabled(false);
 
        btnNovo.setEnabled(true);
        btncancelar.setEnabled(false);
        btnsalvar.setEnabled(false);
        btnalterar.setEnabled(false);
        btnpesquisar.setEnabled(true);
        btnexcluir.setEnabled(false);
        Limpar();
    }
 
    void Limpar(){
        txtNome.setText("");
        txtCRM.setText("");
        txtEspecialidade.setText("");
        txtCPF.setText("");
        txtTelefone.setText("");
        txtEmail.setText("");
        txtEndereco.setText("");
        txtDataNascimento.setText("");
        txtObservacoes.setText("");
        cbGenero.setSelectedIndex(0);
        cbTurno.setSelectedIndex(0);
       
 
    }
 
    void Habilitar(){
        txtNome.setEnabled(true);
        txtCRM.setEnabled(true);
        txtEspecialidade.setEnabled(true);
        txtCPF.setEnabled(true);
        txtTelefone.setEnabled(true);
        txtEmail.setEnabled(true);
        txtEndereco.setEnabled(true);
        txtDataNascimento.setEnabled(true);
        txtObservacoes.setEnabled(true);
        cbGenero.setEnabled(true);
        cbTurno.setEnabled(true);
 
    }
 
     void HabilitarParaEdicao(){
       
        txtNome.setEnabled(true);
        txtCRM.setEnabled(false);
        txtEspecialidade.setEnabled(true);
        txtCPF.setEnabled(false);
        txtTelefone.setEnabled(true);
        txtEmail.setEnabled(true);
        txtEndereco.setEnabled(true);
        txtDataNascimento.setEnabled(true);
        txtObservacoes.setEnabled(true);
        cbGenero.setEnabled(true);
        cbTurno.setEnabled(true);
    }
 
    private boolean  Validarcampos() {
        String nome = txtNome.getText();
        String crm = txtCRM.getText();
        String especialidade = txtEspecialidade.getText();
        String cpf = txtCPF.getText();
        String telefone = txtTelefone.getText();
        String email = txtEmail.getText();
        String endereco = txtEndereco.getText();
       // String obs = txtObservacoes.getText();
       //obs.isEmpty()
        int genero = cbGenero.getSelectedIndex();
        int turno = cbTurno.getSelectedIndex();
        Date nascimento = null;
 
    try {
        SimpleDateFormat formatoData = new SimpleDateFormat("dd/MM/yyyy");
        formatoData.setLenient(false);
        nascimento = formatoData.parse(txtDataNascimento.getText());
    } catch (ParseException e) {
       
    }
   
    if (nome.isEmpty() || crm.isEmpty() || especialidade.isEmpty() || cpf.isEmpty() || telefone.isEmpty()
        || email.isEmpty() || endereco.isEmpty() || nascimento == null  || genero == 0 || turno == 0) {
       
        JOptionPane.showMessageDialog(tela, "TODOS os campos são obrigatórios. Verifique o formato da data (dd/MM/yyyy).");
        return false;
    }
    return true;
}
 
   
 
    public TelaMedico(){
        medicoDAO = new MedicoDAO();
        tela = new JFrame("Conecta Saúde");
        tela.setSize(700, 700);
        tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tela.setResizable(false);
        tela.setLayout(new GridBagLayout());
 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.NONE;
 
        int linha = 0;
 
        // Título
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.gridwidth = 5;
        JLabel titulo = new JLabel("Cadastro de Médico");
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        tela.add(titulo, gbc);
        linha++;
 
        // Nome
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("Nome:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        txtNome = new JTextField(15);
        tela.add(txtNome, gbc);
        linha++;
 
        // CRM
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("CRM:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        txtCRM = new JTextField(10);
        tela.add(txtCRM, gbc);
        linha++;
 
        // Especialidade
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("Especialidade:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        txtEspecialidade = new JTextField(15);
        tela.add(txtEspecialidade, gbc);
        linha++;
 
        // CPF
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("CPF:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        txtCPF = new JTextField(10);
        tela.add(txtCPF, gbc);
        linha++;
 
        // Telefone
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("Telefone:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        txtTelefone = new JTextField(10);
        tela.add(txtTelefone, gbc);
        linha++;
 
        // Email
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("Email:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        txtEmail = new JTextField(20);
        tela.add(txtEmail, gbc);
        linha++;
 
        // Endereço
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("Endereço:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        txtEndereco = new JTextField(15);
        tela.add(txtEndereco, gbc);
        linha++;
 
        // Data de Nascimento
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("Data de Nascimento:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        txtDataNascimento = new JTextField(10);
        tela.add(txtDataNascimento, gbc);
        linha++;
       
        // GÊNERO (ComboBox)
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("Gênero:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        cbGenero = new JComboBox<>(new String[]{"Selecione", "Masculino", "Feminino", "Outros"});
        tela.add(cbGenero, gbc);
        linha++;
 
        // Observações
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("Observações:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        txtObservacoes = new JTextArea(4, 20);
        JScrollPane scroll = new JScrollPane(txtObservacoes);
        tela.add(scroll, gbc);
        linha++;
 
        // TURNO (ComboBox)
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("Turno:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        cbTurno = new JComboBox<>(new String[]{"Selecione", "Manhã", "Tarde", "Noite"});
        tela.add(cbTurno, gbc);
 
        linha++;
 
        //Botoes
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
        btnMedico.setForeground(Color.BLACK);
        painelBotoes.add(btnMedico);
        btnMedico.setEnabled(false);
 
        btnPaciente = new JButton("Paciente");
        btnPaciente.setBackground(new Color(49,153,151));
        btnPaciente.setForeground(Color.WHITE);
        painelBotoes.add(btnPaciente);
 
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
   
    TelaInicio();
 
    btnNovo.addActionListener(new ActionListener() {
 
        @Override
        public void actionPerformed(ActionEvent e) {
            modoAlteracao = false;
            Habilitar();
            btnNovo.setEnabled(false);
            btncancelar.setEnabled(true);
            btnsalvar.setEnabled(true);
            btnalterar.setEnabled(false);
            btnpesquisar.setEnabled(false);
            btnexcluir.setEnabled(false);
            Limpar();
        }
       
    });
 
   btnpesquisar.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String crm = txtCRM.getText().trim();
 
            if (crm.isEmpty()) {
                JOptionPane.showMessageDialog(tela, "Por favor, digite o CRM para pesquisar.");
                return;
            }
 
            try {
                Medico medicoEncontrado = medicoDAO.buscarPorCrm(crm);
 
                if (medicoEncontrado != null) {
                    txtNome.setText(medicoEncontrado.getNome());
                    txtDataNascimento.setText(new SimpleDateFormat("dd/MM/yyyy").format(medicoEncontrado.getDataNascimento()));
                    txtEndereco.setText(medicoEncontrado.getEndereco());
                    txtTelefone.setText(medicoEncontrado.getTelefone());
                    txtEmail.setText(medicoEncontrado.getEmail());
                    txtCPF.setText(medicoEncontrado.getCpf()); 
                    txtEspecialidade.setText(medicoEncontrado.getEspecialidade());
                    txtObservacoes.setText(medicoEncontrado.getObservacoes());
 
                String genero = medicoEncontrado.getGenero();
                if ("Masculino".equalsIgnoreCase(genero)) {
                        cbGenero.setSelectedIndex(1);
                } else if ("Feminino".equalsIgnoreCase(genero)) {
                        cbGenero.setSelectedIndex(2);
                } else if ("Outros".equalsIgnoreCase(genero)) {
                        cbGenero.setSelectedIndex(3);
                } else {
                        cbGenero.setSelectedIndex(0);
                }
 
                String turno = medicoEncontrado.getTurno();
                if ("Manhã".equalsIgnoreCase(turno)) {
                        cbTurno.setSelectedIndex(1);
                } else if ("Tarde".equalsIgnoreCase(turno)) {
                        cbTurno.setSelectedIndex(2);
                } else if ("Noite".equalsIgnoreCase(turno)) {
                        cbTurno.setSelectedIndex(3);
                } else {
                        cbTurno.setSelectedIndex(0);
                }
 
                txtNome.setEnabled(false);
                txtEspecialidade.setEnabled(false);
                txtCPF.setEnabled(false); 
                txtTelefone.setEnabled(false);
                txtEmail.setEnabled(false);
                txtEndereco.setEnabled(false);
                txtDataNascimento.setEnabled(false);
                txtObservacoes.setEnabled(false);
                cbGenero.setEnabled(false);
                cbTurno.setEnabled(false);
                txtCRM.setEnabled(true);
 
                btnNovo.setEnabled(false);
                btncancelar.setEnabled(true);
                btnsalvar.setEnabled(false);
                btnpesquisar.setEnabled(true);
                btnalterar.setEnabled(true);
                btnexcluir.setEnabled(true);
 
                } else {
                JOptionPane.showMessageDialog(tela, "Médico com CRM " + crm + " não encontrado.");
                Limpar();
                TelaInicio();
                txtCRM.setText(crm);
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
 
            btnsalvar.setEnabled(true);
            btnNovo.setEnabled(false);
            btnalterar.setEnabled(false);
            btnpesquisar.setEnabled(false);
            btnexcluir.setEnabled(false);
    }
    });
 
    btnsalvar.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!Validarcampos()) {
            return;
        }

        if (modoAlteracao) {
        int confirmacao = JOptionPane.showConfirmDialog(tela, "Tem certeza que deseja alterar os dados deste médico?", "Confirmar Alteração", JOptionPane.YES_NO_OPTION);
            if (confirmacao != JOptionPane.YES_OPTION) {
            return;
            }
        }
 
        try {
            Medico medico = new Medico();
            medico.setCpf(txtCPF.getText());
            medico.setNome(txtNome.getText());
 
            SimpleDateFormat formatoData = new SimpleDateFormat("dd/MM/yyyy");
            Date dataNascimento = formatoData.parse(txtDataNascimento.getText());
            medico.setDataNascimento(dataNascimento);
 
            int pegarGenero = cbGenero.getSelectedIndex();
            if (pegarGenero == 1) {
                medico.setGenero("Masculino");
            } else if (pegarGenero == 2) {
                medico.setGenero("Feminino");
            } else if (pegarGenero == 3) {
                medico.setGenero("Outros");
            } else {
                medico.setGenero("");
            }
 
            medico.setTelefone(txtTelefone.getText());
            medico.setEmail(txtEmail.getText());
            medico.setEndereco(txtEndereco.getText());
            medico.setCrm(txtCRM.getText());
            medico.setEspecialidade(txtEspecialidade.getText());
 
            int pegarTurno = cbTurno.getSelectedIndex();
            if (pegarTurno == 1) {
                medico.setTurno("Manhã");
            } else if (pegarTurno == 2) {
                medico.setTurno("Tarde");
            } else if (pegarTurno == 3) {
                medico.setTurno("Noite");
            } else {
                medico.setTurno("");
            }
 
            medico.setObservacoes(txtObservacoes.getText());
 
            // LOGICA DE SALVAR/ALTERAR
            if (modoAlteracao) {
                medicoDAO.alterar(medico);
                JOptionPane.showMessageDialog(tela, "Médico alterado com sucesso!");
            } else {
                medicoDAO.salvar(medico);
                JOptionPane.showMessageDialog(tela, "Salvo com sucesso!");
            }
 
            Limpar();
            TelaInicio();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(tela, "Erro ao salvar/alterar: " + ex.getMessage());
        }
    }
    });
 
    btnexcluir.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String crm = txtCRM.getText().trim();
 
            int confirmacao = JOptionPane.showConfirmDialog(tela, "ATENÇÃO: Deseja realmente excluir o médico com CRM " + crm + "?", "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
 
            if (confirmacao == JOptionPane.YES_OPTION) {
                try {
                    medicoDAO.excluir(crm);
                    JOptionPane.showMessageDialog(tela, "Médico excluído com sucesso!");
                    Limpar();
                    TelaInicio();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(tela, "Erro ao excluir: " + ex.getMessage());
                }
            }
        }
    });
 
      btncancelar.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            TelaInicio();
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