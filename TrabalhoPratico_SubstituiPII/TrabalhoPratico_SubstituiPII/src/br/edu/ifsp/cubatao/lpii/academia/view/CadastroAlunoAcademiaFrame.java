package br.edu.ifsp.cubatao.lpii.academia.view;

import br.edu.ifsp.cubatao.lpii.academia.dao.AlunoAcademiaDAO;
import br.edu.ifsp.cubatao.lpii.academia.model.AlunoAcademia;
import br.edu.ifsp.cubatao.lpii.academia.util.JsonConverter;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;

/**
 * Tela principal de Cadastro de Aluno de Academia.
 * IFSP - Campus Cubatão | LPII (Java) - CTI 471 | Prof. Wellington Tuler Moraes
 * Trabalho Prático - Substitui PII
 */
public class CadastroAlunoAcademiaFrame extends JFrame {

    private JTextField txtNome;
    private JTextField txtIdade;
    private JTextField txtPeso;
    private JTextField txtAltura;
    private JTextField txtObjetivo;

    private JButton btnIncluir;
    private JButton btnLimpar;
    private JButton btnApresentaDados;
    private JButton btnSair;

    private final AlunoAcademiaDAO alunoDAO;

    public CadastroAlunoAcademiaFrame() {
        this.alunoDAO = new AlunoAcademiaDAO();
        initComponents();
    }

    private void initComponents() {
        setTitle("Cadastro de Aluno de Academia - LPII (CTI 471)");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        // Cabeçalho
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(new Color(28, 78, 128));
        pnlHeader.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JLabel lblTitulo = new JLabel("Cadastro de Aluno de Academia", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSubtitulo = new JLabel("IFSP Campus Cubatão - LPII (Java) | Trabalho Prático (Substitui PII)", SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblSubtitulo.setForeground(new Color(215, 230, 245));

        pnlHeader.add(lblTitulo, BorderLayout.NORTH);
        pnlHeader.add(lblSubtitulo, BorderLayout.SOUTH);
        add(pnlHeader, BorderLayout.NORTH);

        // Formulário com os 5 campos obrigatórios
        JPanel pnlCampos = new JPanel(new GridBagLayout());
        pnlCampos.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 20, 5, 20),
                BorderFactory.createTitledBorder("Dados do Aluno")
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("SansSerif", Font.BOLD, 13);
        Font fieldFont = new Font("SansSerif", Font.PLAIN, 13);

        // 1. Nome (String)
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setFont(labelFont);
        txtNome = new JTextField(25);
        txtNome.setFont(fieldFont);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;
        pnlCampos.add(lblNome, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        pnlCampos.add(txtNome, gbc);

        // 2. Idade (int)
        JLabel lblIdade = new JLabel("Idade:");
        lblIdade.setFont(labelFont);
        txtIdade = new JTextField(25);
        txtIdade.setFont(fieldFont);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        pnlCampos.add(lblIdade, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        pnlCampos.add(txtIdade, gbc);

        // 3. Peso (float)
        JLabel lblPeso = new JLabel("Peso (kg):");
        lblPeso.setFont(labelFont);
        txtPeso = new JTextField(25);
        txtPeso.setFont(fieldFont);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        pnlCampos.add(lblPeso, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        pnlCampos.add(txtPeso, gbc);

        // 4. Altura (float)
        JLabel lblAltura = new JLabel("Altura (m):");
        lblAltura.setFont(labelFont);
        txtAltura = new JTextField(25);
        txtAltura.setFont(fieldFont);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.0;
        pnlCampos.add(lblAltura, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1.0;
        pnlCampos.add(txtAltura, gbc);

        // 5. Objetivo (String)
        JLabel lblObjetivo = new JLabel("Objetivo:");
        lblObjetivo.setFont(labelFont);
        txtObjetivo = new JTextField(25);
        txtObjetivo.setFont(fieldFont);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.0;
        pnlCampos.add(lblObjetivo, gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.weightx = 1.0;
        pnlCampos.add(txtObjetivo, gbc);

        add(pnlCampos, BorderLayout.CENTER);

        // Painel com os 4 botões obrigatórios
        JPanel pnlBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        pnlBotoes.setBorder(BorderFactory.createEmptyBorder(0, 15, 10, 15));

        btnIncluir = new JButton("Incluir");
        btnLimpar = new JButton("Limpar");
        btnApresentaDados = new JButton("Apresenta Dados");
        btnSair = new JButton("Sair");

        Dimension btnSize = new Dimension(135, 34);
        Font btnFont = new Font("SansSerif", Font.BOLD, 12);

        for (JButton btn : new JButton[]{btnIncluir, btnLimpar, btnApresentaDados, btnSair}) {
            btn.setPreferredSize(btnSize);
            btn.setFont(btnFont);
        }

        btnIncluir.setBackground(new Color(40, 130, 75));
        btnIncluir.setForeground(Color.WHITE);
        btnIncluir.setOpaque(true);

        btnApresentaDados.setBackground(new Color(28, 78, 128));
        btnApresentaDados.setForeground(Color.WHITE);
        btnApresentaDados.setOpaque(true);

        btnSair.setBackground(new Color(175, 50, 50));
        btnSair.setForeground(Color.WHITE);
        btnSair.setOpaque(true);

        pnlBotoes.add(btnIncluir);
        pnlBotoes.add(btnLimpar);
        pnlBotoes.add(btnApresentaDados);
        pnlBotoes.add(btnSair);

        add(pnlBotoes, BorderLayout.SOUTH);

        // Eventos dos botões
        btnIncluir.addActionListener(e -> incluirAluno());
        btnLimpar.addActionListener(e -> limparCampos());
        btnApresentaDados.addActionListener(e -> apresentarDadosJson());
        btnSair.addActionListener(e -> sairAplicacao());

        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Lê os dados atualmente digitados nos campos da tela e constrói
     * o objeto AlunoAcademia com os tipos especificados (String, int, float, float, String).
     */
    private AlunoAcademia lerDadosDaTela() {
        String nome = txtNome.getText();
        String objetivo = txtObjetivo.getText();

        int idade = parseIntSemConsistencia(txtIdade.getText());
        float peso = parseFloatSemConsistencia(txtPeso.getText());
        float altura = parseFloatSemConsistencia(txtAltura.getText());

        return new AlunoAcademia(nome, idade, peso, altura, objetivo);
    }

    private int parseIntSemConsistencia(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return 0;
        }
        return Integer.parseInt(texto.trim());
    }

    private float parseFloatSemConsistencia(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return 0.0f;
        }
        return Float.parseFloat(texto.trim().replace(",", "."));
    }

    /**
     * Botão 1: Incluir (registra no banco de dados, sem consistência).
     */
    private void incluirAluno() {
        try {
            AlunoAcademia aluno = lerDadosDaTela();
            alunoDAO.incluir(aluno);
            JOptionPane.showMessageDialog(
                    this,
                    "Aluno incluído no banco de dados com sucesso!",
                    "Inclusão Realizada",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro de conversão numérica nos campos Idade, Peso ou Altura.\nDetalhes: " + ex.getMessage(),
                    "Erro de Formato",
                    JOptionPane.ERROR_MESSAGE
            );
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao incluir aluno no banco de dados:\n" + ex.getMessage(),
                    "Erro de Banco de Dados",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Botão 2: Limpar.
     */
    private void limparCampos() {
        txtNome.setText("");
        txtIdade.setText("");
        txtPeso.setText("");
        txtAltura.setText("");
        txtObjetivo.setText("");
        txtNome.requestFocus();
    }

    /**
     * Botão 3: Apresenta Dados (converte os dados da tela para JSON e exibe em JOptionPane).
     */
    private void apresentarDadosJson() {
        try {
            AlunoAcademia aluno = lerDadosDaTela();
            String json = JsonConverter.toJson(aluno);
            JOptionPane.showMessageDialog(
                    this,
                    json,
                    "Dados do Aluno (Formato JSON)",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Erro ao converter os campos numéricos (Idade, Peso ou Altura) para gerar o JSON.\nDetalhes: " + ex.getMessage(),
                    "Erro de Conversão",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * Botão 4: Sair.
     */
    private void sairAplicacao() {
        dispose();
        System.exit(0);
    }
}
