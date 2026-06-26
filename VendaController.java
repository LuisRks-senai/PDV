package controller;

import model.*;
import service.Caixa;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class VendaController {

    private ArrayList<Produto> produtos;
    private ArrayList<Venda> historico;
    private Venda venda;
    private Caixa caixa;
    private double desconto;

    public VendaController() {
        produtos = new ArrayList<>();
        historico = new ArrayList<>();
        venda = new Venda();
        caixa = new Caixa();

        produtos.add(new Produto(1, "Refrigerante", 7.50, 20));
        produtos.add(new Produto(2, "Chocolate", 4.00, 35));
        produtos.add(new Produto(3, "Agua", 2.50, 50));
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public ArrayList<Venda> getHistorico() {
        return historico;
    }

    public Venda getVenda() {
        return venda;
    }

    public int getQuantidadeVendas() {
        return historico.size();
    }

    public double getFaturamentoTotal() {
        double total = 0;
        for (Venda v : historico) {
            total += v.calcularTotal();
        }
        return total;
    }

    public Produto buscarProduto(int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) return p;
        }
        return null;
    }

    public Produto buscarProduto(String nome) {
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome)) return p;
        }
        return null;
    }

    public boolean adicionarItem(int codigo, int qtd) {
        Produto p = buscarProduto(codigo);
        if (p == null || p.getEstoque() < qtd || qtd <= 0) return false;

        venda.adicionarItem(new ItemVenda(p, qtd));
        return true;
    }

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }

    public double getDescontoValor() {
        return venda.calcularTotal() * (desconto / 100);
    }

    public double getTotal() {
        return venda.calcularTotal() - getDescontoValor();
    }

    public double calcularTroco(double pago) {
        return caixa.calcularTroco(pago, getTotal());
    }

    public boolean finalizarVenda(double pago) {
        if (venda.getItens().isEmpty()) return false;

        for (ItemVenda i : venda.getItens()) {
            i.getProduto().baixarEstoque(i.getQuantidade());
        }

        historico.add(venda);
        gerarCupom(pago);

        venda = new Venda();
        desconto = 0;
        return true;
    }

    private void gerarCupom(double pago) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("cupom.txt", true))) {
            pw.println("DATA: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
            pw.println("=========== CUPOM DE VENDA ===========");

            for (ItemVenda i : venda.getItens()) {
                pw.println(i.getProduto().getNome() + " x" + i.getQuantidade() + " = R$ " + i.getSubtotal());
            }

            pw.println("--------------------------------------");
            pw.println("Subtotal: R$ " + venda.calcularTotal());
            pw.println("Desconto: R$ " + getDescontoValor());
            pw.println("TOTAL: R$ " + getTotal());
            pw.println("Pago: R$ " + pago);
            pw.println("Troco: R$ " + caixa.calcularTroco(pago, getTotal()));
            pw.println("======================================\n");
        } catch (Exception e) {
            System.err.println("Erro ao gerar cupom: " + e.getMessage());
        }
    }
}