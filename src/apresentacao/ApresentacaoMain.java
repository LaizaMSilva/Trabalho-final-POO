package apresentacao;


import javax.swing.SwingUtilities;


public class ApresentacaoMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaLogin login = new TelaLogin();
            login.setVisible(true);
        });
    }
}