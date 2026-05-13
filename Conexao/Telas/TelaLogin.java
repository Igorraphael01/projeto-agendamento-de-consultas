package Telas;
 
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import BANCO.LoginDAO;  
 
public class TelaLogin {
    private JFrame tela;
    private JTextField txtUsuario;
    private JPasswordField jpfSenha;
    private JLabel lblTitulo, lblUsuario, lblSenha, lblImagem;
    private JButton btnEntrar;
    private LoginDAO loginDAO;
 
    public TelaLogin() {
        loginDAO = new LoginDAO();
 
        tela = new JFrame("Conecta Saúde");
        tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        tela.setSize(700, 700);
        tela.setResizable(false);
        tela.setLayout(new GridBagLayout());
 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
 
        int linha = 0;
 
        // TÍTULO
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.gridwidth = 2;
        lblTitulo = new JLabel("CONECTA SAÚDE");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 30));
        tela.add(lblTitulo, gbc);
        linha++;
 
        // IMAGEM
        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.gridwidth = 2;
        lblImagem = new JLabel();
        ImageIcon imagem = new ImageIcon("Telas/Imagens/hospital 3.png");
        lblImagem.setIcon(imagem);
        lblImagem.setHorizontalTextPosition(SwingConstants.CENTER);
        lblImagem.setVerticalTextPosition(SwingConstants.BOTTOM);
        tela.add(lblImagem, gbc);
        linha++;
 
        // USUÁRIO
        gbc.gridwidth = 1;
        gbc.gridy = linha;
        gbc.gridx = 0;
        lblUsuario = new JLabel("Usuário:");
        tela.add(lblUsuario, gbc);
 
        gbc.gridx = 1;
        txtUsuario = new JTextField(15);
        tela.add(txtUsuario, gbc);
        linha++;
 
        // SENHA
        gbc.gridx = 0;
        gbc.gridy = linha;
        lblSenha = new JLabel("Senha:");
        tela.add(lblSenha, gbc);
 
        gbc.gridx = 1;
        jpfSenha = new JPasswordField(15);
        tela.add(jpfSenha, gbc);
        linha++;
 
        // BOTÃO ENTRAR
        gbc.gridwidth = 2;
        gbc.gridx = 0;
        gbc.gridy = linha;
        btnEntrar = new JButton("Entrar");
        btnEntrar.setBackground(new Color(49, 153, 151));
        btnEntrar.setForeground(Color.WHITE);
        tela.add(btnEntrar, gbc);
 
        // EVENTO DE LOGIN
        btnEntrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = txtUsuario.getText().trim();
                String senha = new String(jpfSenha.getPassword()).trim();
 
                if (loginDAO.autenticar(usuario, senha)) {
                    JOptionPane.showMessageDialog(tela, "Login realizado com sucesso!");
                    new TelaInicial(); 
                    tela.dispose();
                } else {
                    JOptionPane.showMessageDialog(tela, "Usuário ou senha incorretos!");
                }
            }
        });
 
        tela.setLocationRelativeTo(null); 
        tela.setVisible(true);
    }
 
    public static void main(String[] args) {
        new TelaLogin();
    }
}
 