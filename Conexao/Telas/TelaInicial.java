package Telas;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
 
public class TelaInicial {
    private JButton btnInicio, btnAgenda, btnMedico, btnPaciente, btnSair;
    private JLabel lblTitulo, lblSub;
 
    @SuppressWarnings("Convert2Lambda")
    public TelaInicial() {
        JFrame tela = new JFrame("Conecta Saúde");
        tela.setSize(700, 700);
        tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tela.setResizable(false);
        tela.setLayout(new GridBagLayout());
 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.LINE_START;
 
        int linha = 0;
 
        // TÍTULO
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = linha;
        lblTitulo = new JLabel("Tela Inicial");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 30));
        tela.add(lblTitulo, gbc);
        linha++;
 
        // SUBTÍTULO
        gbc.gridx = 0;
        gbc.gridy = linha;
        lblSub = new JLabel("Seja bem-vindo(a)!");
        lblSub.setFont(new Font("Arial", Font.PLAIN, 16));
        tela.add(lblSub, gbc);
        linha++;
 
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

 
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
        btnPaciente.setForeground(Color.WHITE);
        painelBotoes.add(btnPaciente);
 
        btnAgenda = new JButton("Agendamento");
        btnAgenda.setBackground(new Color(49,153,151));
        btnAgenda.setForeground(Color.WHITE);
        painelBotoes.add(btnAgenda);
 
        btnSair = new JButton("Sair");
        btnSair.setBackground(new Color(49,153,151));
        btnSair.setForeground(Color.WHITE);
        painelBotoes.add(btnSair);
 
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.gridwidth = 5;
        gbc.anchor = GridBagConstraints.CENTER;
        tela.add(painelBotoes, gbc);
 
        // EVENTOS
        btnAgenda.addActionListener(new ActionListener() {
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