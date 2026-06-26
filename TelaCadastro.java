package view;

import model.Cliente;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class TelaCadastro extends JFrame {

    private JTextField txtNome;
    private JTextField txtCpf;
    private ArrayList<Cliente> clientes;

    public TelaCadastro(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
        setTitle("Cadastro de Clientes");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Nome"));
        txtNome = new JTextField();
        add(txtNome);
        add(new JLabel("CPF"));
        txtCpf = new JTextField();
        add(txtCpf);

        JButton btnSalvar = new JButton("Salvar");
        add(btnSalvar);

        btnSalvar.addActionListener(e -> {
            try {
                String nome = txtNome.getText();
                String cpf = txtCpf.getText();

                if(nome.isEmpty() || cpf.isEmpty()) {
                    throw new Exception("Campos vazios");
                }

                Cliente cliente = new Cliente(clientes.size() + 1, nome, cpf);
                clientes.add(cliente);

                JOptionPane.showMessageDialog(this, "Cliente cadastrado!");
                limparCampos();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao cadastrar! Preencha todos os campos.");
            }
        });
    }

    private void limparCampos() {
        txtNome.setText("");
        txtCpf.setText("");
    }
}