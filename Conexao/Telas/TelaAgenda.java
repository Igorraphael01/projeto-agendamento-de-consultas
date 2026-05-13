package Telas;
import BANCO.AgendaDAO;
import CLASSES.Agenda;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;

import javax.swing.*;
 
public class TelaAgenda  {
   
private JTextField txtpaciente, txtcpf, txtmedico, txtcrm, txtsala, txtData, txtteste;
private JComboBox <String> cbhorario;
private JButton btnsalvar, btnpesquisar, btnexcluir, btncancelar, btnalterar, btnPaciente, btnInicio, btnAgendar, btnMedico, btnNovo, btnSair;
private JLabel lbltitulo, lblpaciente, lblcpf, lblmedico, lblcrm, lblsala, lblhorario, lblteste;
private boolean modoAlteracao = false; 

void  limpar(){
    txtpaciente.setText("");;
    txtcpf.setText("");
    txtmedico.setText("");;
    txtcrm.setText("");
    txtsala.setText("");
    cbhorario.setSelectedIndex(0);
    txtData.setText("");
}
void Inicio(){
    txtpaciente.setEnabled(false);
    txtcpf.setEnabled(true);
    txtmedico.setEnabled(false);
    txtcrm.setEnabled(true);
    txtsala.setEnabled(false);
    txtData.setEnabled(false);
    cbhorario.setEnabled(false);
     
   
    btnNovo.setEnabled(true);
    btnpesquisar.setEnabled(true);
    btnalterar.setEnabled(false);
    btncancelar.setEnabled(false);
    btnexcluir.setEnabled(false);
    btnsalvar.setEnabled(false);
    limpar();
    modoAlteracao = false;
}
 
private boolean Validarcampos() {
    String cpf = txtcpf.getText();
    String crm = txtcrm.getText();
    String nomeP = txtpaciente.getText();
    String nomeM = txtmedico.getText();
    String dataStr = txtData.getText();
    String horario = (String) cbhorario.getSelectedItem();
    String sala = txtsala.getText();

    if (cpf.isEmpty() || crm.isEmpty() || nomeP.isEmpty() || nomeM.isEmpty() || dataStr.isEmpty() || horario.equals("Selecione o Horário") || sala.isEmpty()) {
        JOptionPane.showMessageDialog(null, "TODOS os campos são obrigatórios. Verifique a Data (DD/MM/YYYY) e o Horário.", "Validação", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    try {
        new SimpleDateFormat("dd/MM/yyyy").parse(dataStr);
    } catch (java.text.ParseException e) {
        JOptionPane.showMessageDialog(null, "Formato de data inválido. Use DD/MM/YYYY.", "Validação", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    return true;
}

void habilitar(){
    txtpaciente.setEnabled(true);
    txtcpf.setEnabled(true);
    txtmedico.setEnabled(true);
    txtcrm.setEnabled(true);
    txtsala.setEnabled(true);
    txtData.setEnabled(true);
    cbhorario.setEnabled(true);
    limpar();
 
}
 
 
void modoEdicao() {
    txtcpf.setEnabled(false);
    txtcrm.setEnabled(false);
    txtData.setEnabled(false);
    cbhorario.setEnabled(false);
    
    txtsala.setEnabled(true);
    txtpaciente.setEnabled(true); 
    txtmedico.setEnabled(true);  
    
    // Botões
    btnsalvar.setEnabled(true); 
    btncancelar.setEnabled(true);
    btnNovo.setEnabled(false);
    btnpesquisar.setEnabled(false);
    btnalterar.setEnabled(false); 
    btnexcluir.setEnabled(false); 
    
    modoAlteracao = true;
}

void preencherCampos(Agenda agenda) {
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    
    txtcpf.setText(agenda.getCpfP());
    txtcrm.setText(agenda.getCrm());
    txtData.setText(sdf.format(agenda.getData()));
    cbhorario.setSelectedItem(agenda.getHorario());
    txtsala.setText(agenda.getSala());
    txtpaciente.setText(agenda.getNomeP());
    txtmedico.setText(agenda.getNomeM());
}
 
public TelaAgenda(){
    final AgendaDAO dao = new AgendaDAO();
    final java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
 
    JFrame tela = new JFrame("Conecta Saúde");
    tela.setSize(700, 700);
    tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    tela.setResizable(false);
    tela.getContentPane().setLayout(new GridBagLayout());
 
    tela.setLayout(new GridBagLayout());
 
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(5,5,5,5);
    gbc.anchor = GridBagConstraints.WEST;
    gbc.fill = GridBagConstraints.NORTH;
   
    int linha = 0;
   
    // Título
    gbc.gridwidth = 5;
    gbc.gridx = 0;
    gbc.gridy = linha;
    lbltitulo = new JLabel("Agendar Consulta", SwingConstants.CENTER);
    lbltitulo.setFont(new Font("Arial", Font.BOLD, 30));
    tela.add(lbltitulo, gbc);
   
    linha++;
   
    // Paciente
    gbc.gridwidth = 1;
    gbc.gridx = 0;
    gbc.gridy = linha;
    lblpaciente = new JLabel("Nome do paciente:");
    tela.add(lblpaciente, gbc);
   
    txtpaciente = new JTextField(20);
    gbc.gridx = 1;
    gbc.gridwidth = 2;
    tela.add(txtpaciente, gbc);
   
    linha++;
   
    // CPF
    gbc.gridwidth = 1;
    gbc.gridx = 0;
    gbc.gridy = linha;
    lblcpf = new JLabel("CPF do paciente:");
    tela.add(lblcpf, gbc);
   
    txtcpf = new JTextField(10);
    gbc.gridx = 1;
    gbc.gridwidth = 2;
    tela.add(txtcpf, gbc);
   
    linha++;
   
    // Médico
    gbc.gridwidth = 1;
    gbc.gridx = 0;
    gbc.gridy = linha;
    lblmedico = new JLabel("Médico:");
    tela.add(lblmedico, gbc);
   
    txtmedico = new JTextField(20);
    gbc.gridx = 1;
    gbc.gridwidth = 2;
    tela.add(txtmedico, gbc);
   
    linha++;
   
    // CRM
    gbc.gridwidth = 1;
    gbc.gridx = 0;
    gbc.gridy = linha;
    lblcrm = new JLabel("CRM:");
    tela.add(lblcrm, gbc);
   
    txtcrm = new JTextField(10);
    gbc.gridx = 1;
    gbc.gridwidth = 2;
    tela.add(txtcrm, gbc);
   
    linha++;
   
    // Data
    gbc.gridwidth = 1;
    gbc.gridx = 0;
    gbc.gridy = linha;
    JLabel lbldata = new JLabel("Data:");
    tela.add(lbldata, gbc);
     
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        tela.add(new JLabel("Data da Consulta:"), gbc);
        gbc.gridwidth = 2;
        gbc.gridx = 1;
        txtData = new JTextField(10);
        tela.add(txtData, gbc);
        linha++;
 
    linha++;
   
    // Horário
    gbc.gridwidth = 1;
    gbc.gridx = 0;
    gbc.gridy = linha;
    lblhorario = new JLabel("Horário:");
    tela.add(lblhorario, gbc);
   
    String[] horarios = {
        "Selecione o Horário", "08:00", "08:30", "09:00", "09:30", "10:00", "10:30", "11:00", "11:30",
        "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30", "17:00"
    };
    gbc.gridx = 1;
    gbc.gridwidth = 2;
    cbhorario = new JComboBox<>(horarios);
    tela.add(cbhorario, gbc);
   
    linha++;
  
    // Sala
    gbc.gridwidth = 1;
    gbc.gridx = 0;
    gbc.gridy = linha;
    lblsala = new JLabel("Sala:");
    tela.add(lblsala, gbc);
   
    txtsala = new JTextField(5);
    gbc.gridx = 1;
    gbc.gridwidth = 2;
    tela.add(txtsala, gbc);
   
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
         btnMedico.setForeground(Color.white);
         painelBotoes.add(btnMedico);
         
         btnPaciente = new JButton("Paciente");
         btnPaciente.setBackground(new Color(49,153,151));
         btnPaciente.setForeground(Color.WHITE);
         painelBotoes.add(btnPaciente);
         
         btnAgendar = new JButton("Agendamento");
         btnAgendar.setBackground(new Color(49,153,151));
         btnAgendar.setForeground(Color.black);
         painelBotoes.add(btnAgendar);
         btnAgendar.setEnabled(false);
 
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
     
        Inicio();
 
 
    btnNovo.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            habilitar();
            btnNovo.setEnabled(false);
            btnpesquisar.setEnabled(false);
            btnalterar.setEnabled(false);
            btncancelar.setEnabled(true);
            btnexcluir.setEnabled(false);
            btnsalvar.setEnabled(true);
    }
});
 
btnpesquisar.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        String cpf = txtcpf.getText().trim();
        String crm = txtcrm.getText().trim();
        
        if (cpf.isEmpty() || crm.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Para pesquisar um agendamento, informe o CPF do paciente e a CRM do médico.", "Pesquisa", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Agenda agendaEncontrada = dao.buscarPrimeiroPorCpfECrm(cpf, crm); 

            if (agendaEncontrada != null) {
                preencherCampos(agendaEncontrada); 

                txtcpf.setEnabled(false);
                txtcrm.setEnabled(false);
                txtData.setEnabled(false);
                cbhorario.setEnabled(false);

                btnalterar.setEnabled(true);
                btnexcluir.setEnabled(true);
                btncancelar.setEnabled(true);
                btnNovo.setEnabled(false);
                btnpesquisar.setEnabled(false);
                
                JOptionPane.showMessageDialog(null, "Agendamento encontrado! Altere os Nomes/Sala e clique em ALTERAR, ou clique em EXCLUIR.", "Pesquisa", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Nenhuma consulta encontrada com as chaves informadas.", "Pesquisa", JOptionPane.INFORMATION_MESSAGE);
                Inicio();
                txtcpf.setText(cpf);
                txtcrm.setText(crm);
            }

        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao pesquisar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
});

btnalterar.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        modoEdicao(); 
        JOptionPane.showMessageDialog(null, "Campos liberados para edição. Altere o Nome do Paciente/Médico ou a Sala e clique em SALVAR.", "Alterar", JOptionPane.INFORMATION_MESSAGE);
    }
});

btnexcluir.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        int confirm = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja EXCLUIR este agendamento?", "Confirmação", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                String cpf = txtcpf.getText();
                String crm = txtcrm.getText();
                String horario = cbhorario.getSelectedItem().toString();
                java.util.Date dataUtil = sdf.parse(txtData.getText());

                dao.excluir(cpf, crm, dataUtil, horario);
                JOptionPane.showMessageDialog(null, "Agendamento excluído com sucesso!", "Excluir", JOptionPane.INFORMATION_MESSAGE);
                Inicio();

            } catch (java.text.ParseException pe) {
                    JOptionPane.showMessageDialog(null, "Erro ao converter a data para exclusão. Verifique o formato.", "Erro de Data", JOptionPane.ERROR_MESSAGE);
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(null, "Erro ao excluir: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
});
 
btncancelar.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        Inicio();
    }
});
 
btnsalvar.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!Validarcampos()) {
            return;
        }

        try {
            String cpf = txtcpf.getText();
            String crm = txtcrm.getText();
            String nomeP = txtpaciente.getText();
            String nomeM = txtmedico.getText();
            String dataStr = txtData.getText();
            String horario = (String) cbhorario.getSelectedItem();
            String sala = txtsala.getText();
            
            java.util.Date dataUtil = sdf.parse(dataStr);
            
            Agenda agendamento = new Agenda();
            agendamento.setCpfP(cpf);
            agendamento.setCrm(crm);
            agendamento.setNomeP(nomeP);
            agendamento.setNomeM(nomeM);
            agendamento.setData(dataUtil);
            agendamento.setHorario(horario);
            agendamento.setSala(sala);

            if (modoAlteracao) {
                int confirmacao = JOptionPane.showConfirmDialog(null, "Confirmar alteração do agendamento?", "Confirmar Alteração", JOptionPane.YES_NO_OPTION);
                if (confirmacao == JOptionPane.YES_OPTION) {
                    dao.alterar(agendamento);
                    JOptionPane.showMessageDialog(null, "Alteração salva com sucesso!", "Alterar", JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                dao.salvar(agendamento);
                JOptionPane.showMessageDialog(null, "Agendamento salvo com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }

            Inicio(); 

        } catch (java.text.ParseException pe) {
            JOptionPane.showMessageDialog(null, "Erro no formato da data. Use o formato dd/MM/yyyy.", "Erro de Data", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(null, "Erro ao salvar/alterar o agendamento: " + ex.getMessage(), "Erro no Banco de Dados", JOptionPane.ERROR_MESSAGE);
        }
    }
});
       
    btnInicio.addActionListener(new ActionListener() {
 
        @Override
        public void actionPerformed(ActionEvent e) {
           new TelaInicial();
           tela.dispose();
           
        }
       
    });
 
    btnAgendar.addActionListener(new ActionListener() {
 
        @Override
        public void actionPerformed(ActionEvent e) {
           new TelaAgenda();
           tela.dispose();
           
        }
       
    });
 
    btnMedico.addActionListener(new ActionListener() {
 
        @Override
        public void actionPerformed(ActionEvent e) {
           new TelaMedico();
           tela.dispose();
           
        }
       
    });
 
    btnPaciente.addActionListener(new ActionListener() {
 
        @Override
        public void actionPerformed(ActionEvent e) {
           new TelaPaciente();
           tela.dispose();
           
        }
       
    });
 
    btnSair.addActionListener(new ActionListener() {
 
        @Override
        public void actionPerformed(ActionEvent e) {
           new TelaLogin();
           tela.dispose();
           
        }
       
    });
 
  tela.setVisible(true);
}
 
}