package view;

import javax.swing.*;
import java.awt.*;

public class TelaLogin extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtSenha;

    public TelaLogin() {
        setTitle("Login PDV");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(new Color(240, 240, 240));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("BEM VINDO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(new Color(0, 10, 0));

        txtUsuario = new JTextField(15);
        txtSenha = new JPasswordField(15);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBackground(new Color(82, 178, 154));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFocusPainted(false);

        c.gridx = 0; c.gridy = 0;
        p.add(titulo, c);

        c.gridy++;
        p.add(new JLabel("Usuário:"), c);
        c.gridy++;
        p.add(txtUsuario, c);
        c.gridy++;
        p.add(new JLabel("Senha:"), c);
        c.gridy++;
        p.add(txtSenha, c);
        c.gridy++;
        p.add(btnEntrar, c);

        add(p);

        btnEntrar.addActionListener(e -> login());

        getRootPane().setDefaultButton(btnEntrar);

        setVisible(true);
    }

    private void login() {
        String usuario = txtUsuario.getText();
        String senha = String.valueOf(txtSenha.getPassword());

        if(usuario.equals("admin") && senha.equals("1234")){
            new TelaPDV();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos!", "Erro", JOptionPane.ERROR_MESSAGE);
            txtSenha.setText("");
            txtSenha.requestFocus();
        }
    }
}