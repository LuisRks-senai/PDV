package view;

import controller.VendaController;
import model.ItemVenda;
import model.Produto;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class TelaPDV extends JFrame {

    private VendaController controller;
    private JTextField txtCodigo, txtNome, txtQuantidade, txtDesconto, txtPago, txtCliente, txtCpf;
    private JLabel lblTotal, lblTroco;
    private JTable tabelaProdutos, tabelaCarrinho;
    private DefaultTableModel modeloProdutos, modeloCarrinho;

    private final Color FUNDO = new Color(245, 245, 245);
    private final Color BRANCO = Color.WHITE;
    private final Color VERDE = new Color(62, 199, 158);
    private final Color VERMELHO = new Color(235, 54, 70);
    private final Color CINZA = new Color(232, 234, 237);
    private final Color TEXTO = new Color(55, 55, 55);
    private final Color LINHA = new Color(225, 228, 232);

    private JButton btnAdicionar, btnBuscar, btnHistorico, btnFinalizar, btnCancelar, btnNova, btnVincular, btnSelecionar;

    public TelaPDV() {
        controller = new VendaController();

        setTitle("PDV");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initUI();
        initListeners();
        carregarProdutos();

        setVisible(true);
    }

    private void initUI() {
        JPanel principal = new JPanel(new BorderLayout(18, 18));
        principal.setBackground(FUNDO);
        principal.setBorder(new EmptyBorder(10, 15, 10, 15));
        setContentPane(principal);

        JPanel centro = new JPanel(new BorderLayout(18, 0));
        centro.setBackground(FUNDO);

        centro.add(montarEsquerda(), BorderLayout.CENTER);
        centro.add(montarDireita(), BorderLayout.EAST);

        principal.add(centro, BorderLayout.CENTER);
    }

    private JPanel montarEsquerda() {
        JPanel esquerda = new JPanel(new BorderLayout(0, 15));
        esquerda.setBackground(FUNDO);

        JPanel topo = new JPanel(new BorderLayout(0, 10));
        topo.setBackground(FUNDO);
        JLabel titulo = new JLabel("NOVA VENDA");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 34));
        titulo.setForeground(TEXTO);
        topo.add(titulo, BorderLayout.NORTH);

        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        barra.setBackground(BRANCO);
        barra.setBorder(new LineBorder(LINHA));

        txtCodigo = criarCampo(6);
        txtNome = criarCampo(15);
        txtQuantidade = criarCampo(4);
        txtQuantidade.setText("1");
        btnAdicionar = criarBotao("Adicionar", VERDE, Color.WHITE);
        btnBuscar = criarBotao("Buscar Nome", VERDE, Color.WHITE);
        btnHistorico = criarBotao("Histórico", CINZA, TEXTO);

        barra.add(criarLabel("Código:")); barra.add(txtCodigo);
        barra.add(criarLabel("Nome:")); barra.add(txtNome);
        barra.add(criarLabel("Quantidade:")); barra.add(txtQuantidade);
        barra.add(btnAdicionar); barra.add(btnBuscar); barra.add(btnHistorico);
        topo.add(barra, BorderLayout.CENTER);
        esquerda.add(topo, BorderLayout.NORTH);

        JPanel tabelas = new JPanel(new GridLayout(2, 1, 0, 16));
        tabelas.setBackground(FUNDO);
        tabelas.add(criarPainelTabelaProdutos());
        tabelas.add(criarPainelTabelaCarrinho());
        esquerda.add(tabelas, BorderLayout.CENTER);

        esquerda.add(criarFinanceiro(), BorderLayout.SOUTH);

        return esquerda;
    }

    private JPanel criarFinanceiro() {
        JPanel financeiro = new JPanel(new BorderLayout());
        financeiro.setBackground(BRANCO);
        financeiro.setBorder(new CompoundBorder(new LineBorder(LINHA), new EmptyBorder(18, 20, 18, 20)));

        JPanel totalPainel = new JPanel(new GridLayout(2, 1));
        totalPainel.setOpaque(false);
        lblTotal = new JLabel("0,00");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 44));
        totalPainel.add(new JLabel("TOTAL:"));
        totalPainel.add(lblTotal);

        JPanel valores = new JPanel(new GridLayout(3, 2, 10, 10));
        valores.setOpaque(false);
        txtDesconto = criarCampo(8);
        txtDesconto.setText("0,00");
        txtPago = criarCampo(8);
        txtPago.setText("0,00");
        lblTroco = new JLabel("0,00");
        lblTroco.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTroco.setForeground(VERDE);

        valores.add(criarLabel("DESCONTO %:")); valores.add(txtDesconto);
        valores.add(criarLabel("VALOR PAGO:")); valores.add(txtPago);
        valores.add(criarLabel("TROCO:")); valores.add(lblTroco);

        financeiro.add(totalPainel, BorderLayout.WEST);
        financeiro.add(valores, BorderLayout.CENTER);
        return financeiro;
    }

    private JPanel montarDireita() {
        JPanel direita = new JPanel();
        direita.setPreferredSize(new Dimension(280, 0));
        direita.setBackground(BRANCO);
        direita.setBorder(new LineBorder(LINHA));
        direita.setLayout(new BoxLayout(direita, BoxLayout.Y_AXIS));

        JPanel cabecalhoCliente = new JPanel(new BorderLayout());
        cabecalhoCliente.setOpaque(false);
        cabecalhoCliente.setBorder(new EmptyBorder(18, 18, 18, 18));
        JLabel lblCliente = new JLabel("Cadastro de Cliente");
        lblCliente.setFont(new Font("Segoe UI", Font.BOLD, 22));
        JButton fechar = new JButton("✕");
        fechar.setBorder(null);
        fechar.setContentAreaFilled(false);
        fechar.addActionListener(e -> direita.setVisible(false));
        cabecalhoCliente.add(lblCliente, BorderLayout.WEST);
        cabecalhoCliente.add(fechar, BorderLayout.EAST);
        direita.add(cabecalhoCliente);

        txtCliente = criarCampoGrande();
        txtCpf = criarCampoGrande();
        btnVincular = criarBotaoGrande("Vincular Cliente", VERDE, Color.WHITE);
        btnSelecionar = criarBotaoGrande("Selecionar Cliente", VERDE, Color.WHITE);
        btnFinalizar = criarBotaoGrande("Finalizar Venda", VERDE, Color.WHITE);
        btnCancelar = criarBotaoGrande("Cancelar Venda", VERMELHO, Color.WHITE);
        btnNova = criarBotaoGrande("Nova Venda", CINZA, TEXTO);

        direita.add(criarLabelLateral("Nome Completo")); direita.add(txtCliente);
        direita.add(Box.createVerticalStrut(15));
        direita.add(criarLabelLateral("CPF")); direita.add(txtCpf);
        direita.add(Box.createVerticalStrut(30));
        direita.add(btnVincular); direita.add(Box.createVerticalStrut(10));
        direita.add(btnSelecionar);

        direita.add(Box.createVerticalStrut(40));

        direita.add(Box.createVerticalGlue());
        direita.add(btnFinalizar); direita.add(Box.createVerticalStrut(10));
        direita.add(btnCancelar); direita.add(Box.createVerticalStrut(10));
        direita.add(btnNova); direita.add(Box.createVerticalStrut(18));

        return direita;
    }

    private JPanel criarPainelTabelaProdutos() {
        JPanel p = criarPainelTabela("PRODUTOS DISPONÍVEIS EM ESTOQUE");
        modeloProdutos = new DefaultTableModel();
        modeloProdutos.addColumn("CÓDIGO");
        modeloProdutos.addColumn("NOME DO PRODUTO");
        modeloProdutos.addColumn("PREÇO UNIT.");
        modeloProdutos.addColumn("ESTOQUE");
        tabelaProdutos = estilizarTabela(new JTable(modeloProdutos));
        p.add(new JScrollPane(tabelaProdutos), BorderLayout.CENTER);
        return p;
    }

    private JPanel criarPainelTabelaCarrinho() {
        JPanel p = criarPainelTabela("ITENS DA VENDA (CARRINHO)");
        modeloCarrinho = new DefaultTableModel();
        modeloCarrinho.addColumn("PRODUTO");
        modeloCarrinho.addColumn("QUANTIDADE");
        modeloCarrinho.addColumn("PREÇO");
        modeloCarrinho.addColumn("SUBTOTAL");
        tabelaCarrinho = estilizarTabela(new JTable(modeloCarrinho));
        p.add(new JScrollPane(tabelaCarrinho), BorderLayout.CENTER);
        return p;
    }

    private void initListeners() {
        btnAdicionar.addActionListener(e -> {
            try {
                int codigo = Integer.parseInt(txtCodigo.getText());
                int quantidade = Integer.parseInt(txtQuantidade.getText());
                if (controller.adicionarItem(codigo, quantidade)) {
                    atualizarCarrinho();
                } else {
                    JOptionPane.showMessageDialog(this, "Produto não encontrado ou estoque insuficiente.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Código ou quantidade inválidos.");
            }
        });

        btnBuscar.addActionListener(e -> {
            Produto p = controller.buscarProduto(txtNome.getText());
            if (p != null) {
                txtCodigo.setText(String.valueOf(p.getCodigo()));
            } else {
                JOptionPane.showMessageDialog(this, "Produto não encontrado.");
            }
        });

        btnFinalizar.addActionListener(e -> {
            try {
                double desconto = Double.parseDouble(txtDesconto.getText().replace(",", "."));
                double pago = Double.parseDouble(txtPago.getText().replace(",", "."));
                controller.setDesconto(desconto);
                double total = controller.getTotal();
                double troco = controller.calcularTroco(pago);
                controller.finalizarVenda(pago);
                lblTotal.setText(String.format("%.2f", total));
                lblTroco.setText(String.format("%.2f", troco));
                modeloCarrinho.setRowCount(0);
                carregarProdutos();
                JOptionPane.showMessageDialog(this, "Venda finalizada com sucesso!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao finalizar venda.");
            }
        });

        btnCancelar.addActionListener(e -> {
            int op = JOptionPane.showConfirmDialog(this, "Cancelar a venda atual?", "Confirmação", JOptionPane.YES_NO_OPTION);
            if (op == JOptionPane.YES_OPTION) {
                controller = new VendaController();
                modeloCarrinho.setRowCount(0);
                txtCodigo.setText(""); txtNome.setText(""); txtQuantidade.setText("1");
                txtDesconto.setText("0,00"); txtPago.setText("0,00");
                lblTotal.setText("0,00"); lblTroco.setText("0,00");
                carregarProdutos();
            }
        });

        btnNova.addActionListener(e -> {
            txtCodigo.setText(""); txtNome.setText(""); txtQuantidade.setText("1");
            txtDesconto.setText("0,00"); txtPago.setText("0,00");
            lblTotal.setText("0,00"); lblTroco.setText("0,00");
            modeloCarrinho.setRowCount(0);
        });

        btnHistorico.addActionListener(e -> {
            JDialog dialog = new JDialog(this, "Histórico", true);
            dialog.setSize(350, 250);
            dialog.setLocationRelativeTo(this);
            dialog.setLayout(new GridLayout(5, 1, 10, 10));
            dialog.add(new JLabel("Total de vendas", SwingConstants.CENTER));
            dialog.add(new JLabel(String.valueOf(controller.getQuantidadeVendas()), SwingConstants.CENTER));
            dialog.add(new JLabel("Faturamento", SwingConstants.CENTER));
            dialog.add(new JLabel(String.format("R$ %.2f", controller.getFaturamentoTotal()), SwingConstants.CENTER));
            JButton fecharDialog = new JButton("Fechar");
            fecharDialog.addActionListener(ev -> dialog.dispose());
            dialog.add(fecharDialog);
            dialog.setVisible(true);
        });

        btnVincular.addActionListener(e -> {
            if (txtCliente.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o nome do cliente.");
                return;
            }
            JOptionPane.showMessageDialog(this, "Cliente vinculado com sucesso!");
        });

        btnSelecionar.addActionListener(e -> {
            String nome = JOptionPane.showInputDialog(this, "Digite o nome do cliente:");
            if (nome != null && !nome.trim().isEmpty()) txtCliente.setText(nome);
        });
    }

    private void carregarProdutos() {
        modeloProdutos.setRowCount(0);
        for (Produto p : controller.getProdutos()) {
            modeloProdutos.addRow(new Object[]{p.getCodigo(), p.getNome(), String.format("R$ %.2f", p.getPreco()), p.getEstoque()});
        }
    }

    private void atualizarCarrinho() {
        modeloCarrinho.setRowCount(0);
        for (ItemVenda item : controller.getVenda().getItens()) {
            modeloCarrinho.addRow(new Object[]{item.getProduto().getNome(), item.getQuantidade(), String.format("R$ %.2f", item.getProduto().getPreco()), String.format("R$ %.2f", item.getSubtotal())});
        }
        lblTotal.setText(String.format("%.2f", controller.getTotal()));
    }

    private JTextField criarCampo(int colunas) {
        JTextField campo = new JTextField(colunas);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setBorder(new CompoundBorder(new LineBorder(new Color(205, 205, 205)), new EmptyBorder(6, 8, 6, 8)));
        return campo;
    }

    private JTextField criarCampoGrande() {
        JTextField campo = new JTextField();
        campo.setMaximumSize(new Dimension(240, 38));
        campo.setPreferredSize(new Dimension(240, 38));
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setBorder(new CompoundBorder(new LineBorder(new Color(205, 205, 205)), new EmptyBorder(6, 8, 6, 8)));
        return campo;
    }

    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(TEXTO);
        return label;
    }

    private JLabel criarLabelLateral(String texto) {
        JLabel label = new JLabel(texto);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(new EmptyBorder(0, 20, 5, 20));
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        return label;
    }

    private JButton criarBotao(String texto, Color fundo, Color corTexto) {
        JButton botao = new JButton(texto);
        botao.setBackground(fundo);
        botao.setForeground(corTexto);
        botao.setFocusPainted(false);
        botao.setFont(new Font("Segoe UI", Font.BOLD, 13));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    private JButton criarBotaoGrande(String texto, Color fundo, Color corTexto) {
        JButton botao = criarBotao(texto, fundo, corTexto);
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(220, 42));
        botao.setPreferredSize(new Dimension(220, 42));
        return botao;
    }

    private JPanel criarPainelTabela(String titulo) {
        JPanel painel = new JPanel(new BorderLayout(0, 8));
        painel.setBackground(FUNDO);
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTitulo.setForeground(new Color(110, 110, 110));
        painel.add(lblTitulo, BorderLayout.NORTH);
        return painel;
    }

    private JTable estilizarTabela(JTable tabela) {
        tabela.setRowHeight(30);
        tabela.setShowVerticalLines(false);
        tabela.setGridColor(LINHA);
        tabela.setSelectionBackground(new Color(223, 243, 236));
        tabela.setSelectionForeground(TEXTO);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        JTableHeader header = tabela.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(BRANCO);
        header.setForeground(new Color(120, 120, 120));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, LINHA));
        return tabela;
    }
}