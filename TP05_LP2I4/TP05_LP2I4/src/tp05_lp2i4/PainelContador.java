package tp05_lp2i4;

import javax.swing.DefaultListModel;
import javax.swing.SwingUtilities;

/**
 * Trabalho Prático 5 - LP2I4 (Java)
 * IFSP - Câmpus Cubatão | Prof. Wellington Tuler Moraes
 * Aluno: Marcos Daniel Tartaglione dos Santos Andrade
 *
 * Painel que contém a lista de contagem e o rótulo "Final",
 * implementando Runnable para execução em Thread dedicada.
 */
public class PainelContador extends javax.swing.JPanel implements Runnable {

    private final DefaultListModel<Integer> modeloLista;
    private int maximo;
    private Runnable aoFinalizarCallback;

    public PainelContador() {
        initComponents();
        modeloLista = new DefaultListModel<>();
        lstNumeros.setModel(modeloLista);
        lblFim.setVisible(false);
    }

    public void configurarExecucao(int maximo, Runnable aoFinalizarCallback) {
        this.maximo = maximo;
        this.aoFinalizarCallback = aoFinalizarCallback;
        modeloLista.clear();
        lblFim.setVisible(false);
    }

    public void limpar() {
        modeloLista.clear();
        lblFim.setVisible(false);
    }

    @Override
    public void run() {
        for (int i = 0; i < maximo; i++) {
            if (Thread.currentThread().isInterrupted()) {
                return;
            }
            final int valor = i;
            SwingUtilities.invokeLater(() -> {
                modeloLista.addElement(valor);
                int ultimoIndice = modeloLista.getSize() - 1;
                if (ultimoIndice >= 0) {
                    lstNumeros.ensureIndexIsVisible(ultimoIndice);
                }
            });
            Thread.yield();
        }

        SwingUtilities.invokeLater(() -> {
            lblFim.setVisible(true);
            if (aoFinalizarCallback != null) {
                aoFinalizarCallback.run();
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        lstNumeros = new javax.swing.JList<>();
        lblFim = new javax.swing.JLabel();

        jScrollPane1.setViewportView(lstNumeros);

        lblFim.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFim.setText("Final");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                    .addComponent(lblFim, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblFim)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblFim;
    private javax.swing.JList<Integer> lstNumeros;
    // End of variables declaration//GEN-END:variables
}
