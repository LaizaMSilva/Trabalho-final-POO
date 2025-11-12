package apresentacao;

import dados.Episodio;
import dados.Catalogo;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class AdicionarEpisodio extends JDialog {
    private JTextField txtTitulo, txtNumEp, txtNumTemp, txtDuracao, txtSerie;

    public AdicionarEpisodio(JFrame parent) {
        super(parent, "Adicionar Episódio", true);
        setSize(480, 320);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(6, 2, 8, 8));

        add(new JLabel("Título:"));
        txtTitulo = new JTextField(); add(txtTitulo);
        add(new JLabel("Número do episódio:"));
        txtNumEp = new JTextField(); add(txtNumEp);
        add(new JLabel("Número da temporada:"));
        txtNumTemp = new JTextField(); add(txtNumTemp);
        add(new JLabel("Duração (min):"));
        txtDuracao = new JTextField(); add(txtDuracao);
        add(new JLabel("Série pertencente (título):"));
        txtSerie = new JTextField(); add(txtSerie);

        JButton btnOk = new JButton("Salvar");
        btnOk.addActionListener(e -> {
            Episodio ep = new Episodio();
            ep.setTitulo(txtTitulo.getText());
            try {
                ep.setNumeroEpisodio(Integer.parseInt(txtNumEp.getText()));
            } catch (NumberFormatException ex) {
                ep.setNumeroEpisodio(1);
            }
            try {
                ep.setNumeroTemporada(Integer.parseInt(txtNumTemp.getText()));
            } catch (NumberFormatException ex) {
                ep.setNumeroTemporada(1);
            }
            try {
                ep.setDuracao(Integer.parseInt(txtDuracao.getText()));
            } catch (NumberFormatException ex) {
                ep.setDuracao(0);
            }
            ep.setSeriePertence(txtSerie.getText());
            try {
                Catalogo.saveEpisodio(ep);
                JOptionPane.showMessageDialog(this, "Episódio salvo no catálogo.");
                dispose();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
            }
        });

        add(new JLabel());
        add(btnOk);
    }
}
