package br.edu.ifsp.cubatao.lpii.academia;

import br.edu.ifsp.cubatao.lpii.academia.view.CadastroAlunoAcademiaFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Classe principal de inicialização da aplicação.
 * IFSP - Campus Cubatão
 * Disciplina: LPII (Java) - CTI 471
 * Professor: Wellington Tuler Moraes
 * Trabalho Prático - Substitui PII
 */
public class Main {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            CadastroAlunoAcademiaFrame frame = new CadastroAlunoAcademiaFrame();
            frame.setVisible(true);
        });
    }
}
