package br.com.fiap.supply.app;

import br.com.fiap.supply.domain.repository.*;
import br.com.fiap.supply.infra.repository.*;
import br.com.fiap.supply.domain.service.ConsumoService;
import br.com.fiap.supply.infra.db.DbBootstrap;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class MainApp extends JFrame {

    private final ConsumoService service;

    private static final Color DASA_NAVY = Color.decode("#020381");
    private static final Color DASA_WHITE = Color.decode("#FFFFFF");

    public MainApp() {
        DbBootstrap.ensure();
        ItemRepository itemRepo = new JdbcItemRepository();
        UnidadeRepository unidadeRepo = new JdbcUnidadeRepository();
        EstoqueRepository estoqueRepo = new JdbcEstoqueRepository();
        ApontamentoConsumoRepository apontRepo = new JdbcApontamentoConsumoRepository();
        this.service = new ConsumoService(estoqueRepo, apontRepo, itemRepo);

        setTitle("Supply Visibility — Desafio 1 (Java 21)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(DASA_NAVY);
        JLabel title = new JLabel("Supply Visibility — Desafio 1", SwingConstants.LEFT);
        title.setForeground(DASA_WHITE);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        title.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        header.add(title, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        content.setLayout(new GridLayout(0, 1, 10, 10));

        JButton btnApontar = new JButton("Apontar Consumo");
        JButton btnAlerta = new JButton("Alertas (abaixo do mínimo)");
        JButton btnMedia = new JButton("Consumo médio diário");
        JButton btnReposicao = new JButton("Sugerir reposição");
        JButton btnSair = new JButton("Sair");

        for (JButton b : new JButton[]{btnApontar, btnAlerta, btnMedia, btnReposicao, btnSair}) {
            b.setFocusPainted(false);
            b.setBackground(Color.WHITE);
            b.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(DASA_NAVY, 2, true),
                    BorderFactory.createEmptyBorder(10, 12, 10, 12)));
            b.setFont(b.getFont().deriveFont(Font.PLAIN, 14f));
            content.add(b);
        }

        add(content, BorderLayout.CENTER);

        btnApontar.addActionListener(e -> apontarConsumo());
        btnAlerta.addActionListener(e -> checarAlerta());
        btnMedia.addActionListener(e -> calcularMedia());
        btnReposicao.addActionListener(e -> sugerirReposicao());
        btnSair.addActionListener(e -> System.exit(0));
    }

    private void apontarConsumo() {
        try {
            int unidadeId = Integer.parseInt(prompt("Unidade ID:"));
            int itemId = Integer.parseInt(prompt("Item ID:"));
            int qtd = Integer.parseInt(prompt("Quantidade:"));
            String resp = prompt("Responsável:");
            service.registrarConsumo(unidadeId, itemId, qtd, resp);
            info("Consumo registrado com sucesso.");
        } catch (Exception ex) {
            error(ex.getMessage());
        }
    }

    private void checarAlerta() {
        try {
            int unidadeId = Integer.parseInt(prompt("Unidade ID:"));
            int itemId = Integer.parseInt(prompt("Item ID:"));
            boolean alerta = service.ultrapassaEstoqueMinimo(unidadeId, itemId);
            info(alerta ? "Atenção: abaixo do mínimo." : "Estoque OK.");
        } catch (Exception ex) {
            error(ex.getMessage());
        }
    }

    private void calcularMedia() {
        try {
            int unidadeId = Integer.parseInt(prompt("Unidade ID:"));
            int itemId = Integer.parseInt(prompt("Item ID:"));
            LocalDate ini = LocalDate.parse(prompt("Data início (YYYY-MM-DD):"));
            LocalDate fim = LocalDate.parse(prompt("Data fim (YYYY-MM-DD):"));
            var media = service.consumoMedioDiario(itemId, unidadeId, ini, fim);
            info("Média diária: " + media + " (un/dia)");
        } catch (Exception ex) {
            error(ex.getMessage());
        }
    }

    private void sugerirReposicao() {
        try {
            int unidadeId = Integer.parseInt(prompt("Unidade ID:"));
            int itemId = Integer.parseInt(prompt("Item ID:"));
            int s = service.sugerirReposicao(unidadeId, itemId);
            info("Sugestão de reposição: " + s + " unidades.");
        } catch (Exception ex) {
            error(ex.getMessage());
        }
    }

    private String prompt(String msg) {
        return JOptionPane.showInputDialog(this, msg);
    }
    private void info(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Info", JOptionPane.INFORMATION_MESSAGE);
    }
    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
    }
}
