package tp05_lp2i4;

import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.JOptionPane;

/**
 * Trabalho Prático 5 - LP2I4 (Java)
 * IFSP - Câmpus Cubatão | Prof. Wellington Tuler Moraes
 * Aluno: Marcos Daniel Tartaglione dos Santos Andrade
 *
 * Formulário JFrame principal para execução concorrente de duas Threads
 * com prioridades configuráveis entre 1 e 10.
 */
public class FrmTrabalhoPratico5 extends javax.swing.JFrame {

    private Thread thread1;
    private Thread thread2;

    public FrmTrabalhoPratico5() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblMaximo = new javax.swing.JLabel();
        lblPrioridade1 = new javax.swing.JLabel();
        lblPrioridade2 = new javax.swing.JLabel();
        txtMaximo = new javax.swing.JTextField();
        txtPrioridade1 = new javax.swing.JTextField();
        txtPrioridade2 = new javax.swing.JTextField();
        lblChave = new javax.swing.JLabel();
        lblInfoPrioridade = new javax.swing.JLabel();
        btnIniciar = new javax.swing.JButton();
        painelContador1 = new tp05_lp2i4.PainelContador();
        painelContador2 = new tp05_lp2i4.PainelContador();
        btnLimpar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Trabalho Prático 5");
        setResizable(false);

        lblMaximo.setText("Máximo:");

        lblPrioridade1.setText("Prioridade 1:");

        lblPrioridade2.setText("Prioridade 2:");

        lblChave.setFont(new java.awt.Font("Dialog", 0, 36)); // NOI18N
        lblChave.setText("}");

        lblInfoPrioridade.setText("Número entre 1 e 10");

        btnIniciar.setText("Iniciar");
        btnIniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarActionPerformed(evt);
            }
        });

        btnLimpar.setText("Limpar");
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMaximo)
                            .addComponent(lblPrioridade1)
                            .addComponent(lblPrioridade2))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtMaximo)
                            .addComponent(txtPrioridade1)
                            .addComponent(txtPrioridade2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblChave)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblInfoPrioridade))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(painelContador1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(105, 105, 105)
                        .addComponent(painelContador2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(56, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnIniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(220, 220, 220))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(220, 220, 220))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMaximo)
                    .addComponent(txtMaximo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPrioridade1)
                            .addComponent(txtPrioridade1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPrioridade2)
                            .addComponent(txtPrioridade2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblChave, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblInfoPrioridade)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnIniciar)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(painelContador1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(painelContador2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnLimpar)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarActionPerformed
        if ((thread1 != null && thread1.isAlive()) || (thread2 != null && thread2.isAlive())) {
            JOptionPane.showMessageDialog(this,
                    "Aguarde o término da execução atual das threads.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int maximo;
        int prioridade1;
        int prioridade2;

        try {
            maximo = Integer.parseInt(txtMaximo.getText().trim());
            if (maximo <= 0) {
                JOptionPane.showMessageDialog(this,
                        "O valor máximo deve ser um número inteiro maior que zero.",
                        "Valor inválido",
                        JOptionPane.ERROR_MESSAGE);
                txtMaximo.requestFocus();
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Informe um número inteiro válido para o campo Máximo.",
                    "Valor inválido",
                    JOptionPane.ERROR_MESSAGE);
            txtMaximo.requestFocus();
            return;
        }

        try {
            prioridade1 = Integer.parseInt(txtPrioridade1.getText().trim());
            prioridade2 = Integer.parseInt(txtPrioridade2.getText().trim());

            if (prioridade1 < Thread.MIN_PRIORITY || prioridade1 > Thread.MAX_PRIORITY
                    || prioridade2 < Thread.MIN_PRIORITY || prioridade2 > Thread.MAX_PRIORITY) {
                JOptionPane.showMessageDialog(this,
                        "As prioridades 1 e 2 devem ser números inteiros entre 1 e 10.",
                        "Prioridade inválida",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Informe números inteiros válidos (entre 1 e 10) para as prioridades.",
                    "Prioridade inválida",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        btnIniciar.setEnabled(false);
        AtomicInteger finalizadas = new AtomicInteger(0);

        Runnable aoFinalizarUma = () -> {
            if (finalizadas.incrementAndGet() == 2) {
                btnIniciar.setEnabled(true);
            }
        };

        painelContador1.configurarExecucao(maximo, aoFinalizarUma);
        painelContador2.configurarExecucao(maximo, aoFinalizarUma);

        thread1 = new Thread(painelContador1, "Thread-Contador-1");
        thread2 = new Thread(painelContador2, "Thread-Contador-2");

        thread1.setPriority(prioridade1);
        thread2.setPriority(prioridade2);

        thread1.start();
        thread2.start();
    }//GEN-LAST:event_btnIniciarActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        if (thread1 != null && thread1.isAlive()) {
            thread1.interrupt();
        }
        if (thread2 != null && thread2.isAlive()) {
            thread2.interrupt();
        }

        txtMaximo.setText("");
        txtPrioridade1.setText("");
        txtPrioridade2.setText("");

        painelContador1.limpar();
        painelContador2.limpar();

        btnIniciar.setEnabled(true);
        txtMaximo.requestFocus();
    }//GEN-LAST:event_btnLimparActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmTrabalhoPratico5.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new FrmTrabalhoPratico5().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIniciar;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JLabel lblChave;
    private javax.swing.JLabel lblInfoPrioridade;
    private javax.swing.JLabel lblMaximo;
    private javax.swing.JLabel lblPrioridade1;
    private javax.swing.JLabel lblPrioridade2;
    private tp05_lp2i4.PainelContador painelContador1;
    private tp05_lp2i4.PainelContador painelContador2;
    private javax.swing.JTextField txtMaximo;
    private javax.swing.JTextField txtPrioridade1;
    private javax.swing.JTextField txtPrioridade2;
    // End of variables declaration//GEN-END:variables
}
