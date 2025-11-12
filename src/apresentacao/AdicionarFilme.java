package apresentacao;

import dados.Ator;
import dados.Filme;
import dados.Catalogo;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AdicionarFilme extends JDialog {
    private JTextField txtTitulo, txtGenero, txtDuracao, txtAno;
    private DefaultListModel<Ator> elencoPrincipalModel = new DefaultListModel<>();
    private DefaultListModel<Ator> elencoSecundarioModel = new DefaultListModel<>();

    public AdicionarFilme(JFrame parent) {
        super(parent, "Adicionar Filme", true);
        setSize(500, 600);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        JPanel painelDados = new JPanel(new GridLayout(4, 2, 8, 8));
        painelDados.add(new JLabel("Título:"));
        txtTitulo = new JTextField();
        painelDados.add(txtTitulo);
        painelDados.add(new JLabel("Gênero:"));
        txtGenero = new JTextField();
        painelDados.add(txtGenero);
        painelDados.add(new JLabel("Duração (min):"));
        txtDuracao = new JTextField();
        painelDados.add(txtDuracao);
        painelDados.add(new JLabel("Ano de lançamento:"));
        txtAno = new JTextField();
        painelDados.add(txtAno);
        add(painelDados, BorderLayout.NORTH);

        JPanel painelElenco = new JPanel(new GridLayout(2,1,10,10));

        JPanel principalPanel = new JPanel(new BorderLayout());
        principalPanel.setBorder(BorderFactory.createTitledBorder("Elenco Principal"));
        JList<Ator> elencoPrincipalList = new JList<>(elencoPrincipalModel);
        elencoPrincipalList.setCellRenderer((list, value, index, isSelected, cellHasFocus) ->
                new JLabel(value.getNome() + " - " + value.getCalcularIdade() + " anos - " + value.getSexo()));
        principalPanel.add(new JScrollPane(elencoPrincipalList), BorderLayout.CENTER);
        JButton btnAddPrincipal = new JButton("Adicionar Ator");
        btnAddPrincipal.addActionListener(e -> adicionarAtor(elencoPrincipalModel));
        principalPanel.add(btnAddPrincipal, BorderLayout.SOUTH);

        JPanel secundarioPanel = new JPanel(new BorderLayout());
        secundarioPanel.setBorder(BorderFactory.createTitledBorder("Elenco Secundário"));
        JList<Ator> elencoSecundarioList = new JList<>(elencoSecundarioModel);
        elencoSecundarioList.setCellRenderer((list, value, index, isSelected, cellHasFocus) ->
                new JLabel(value.getNome() + " - " + value.getCalcularIdade() + " anos - " + value.getSexo()));
        secundarioPanel.add(new JScrollPane(elencoSecundarioList), BorderLayout.CENTER);
        JButton btnAddSecundario = new JButton("Adicionar Ator");
        btnAddSecundario.addActionListener(e -> adicionarAtor(elencoSecundarioModel));
        secundarioPanel.add(btnAddSecundario, BorderLayout.SOUTH);

        painelElenco.add(principalPanel);
        painelElenco.add(secundarioPanel);
        add(painelElenco, BorderLayout.CENTER);

        JButton btnSalvar = new JButton("Salvar Filme");
        btnSalvar.addActionListener(e -> salvarFilme());
        add(btnSalvar, BorderLayout.SOUTH);
    }

    private void adicionarAtor(DefaultListModel<Ator> model) {
        JTextField nomeField = new JTextField();
        JTextField dataField = new JTextField();
        JComboBox<String> sexoBox = new JComboBox<>(new String[]{"Feminino", "Masculino"});

        Object[] mensagem = {
                "Nome:", nomeField,
                "Data de nascimento (dd-MM-yyyy):", dataField,
                "Sexo:", sexoBox
        };

        int opcao = JOptionPane.showConfirmDialog(this, mensagem, "Adicionar Ator", JOptionPane.OK_CANCEL_OPTION);
        if (opcao == JOptionPane.OK_OPTION) {
            try {
                Ator ator = new Ator();
                ator.setNome(nomeField.getText());
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                ator.setDataNascimento(LocalDate.parse(dataField.getText(), formatter));
                ator.setSexo((String) sexoBox.getSelectedItem());
                model.addElement(ator);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao adicionar ator: " + ex.getMessage());
            }
        }
    }

    private void salvarFilme() {
        try {
            Filme f = new Filme();
            f.setTitulo(txtTitulo.getText());
            f.setGenero(txtGenero.getText());

            try {
                f.setDuracao(Integer.parseInt(txtDuracao.getText()));
            } catch (NumberFormatException ex) {
                f.setDuracao(0);
            }

            try {
                f.setAno(Integer.parseInt(txtAno.getText()));
            } catch (NumberFormatException ex) {
                f.setAno(2000);
            }

            for (int i = 0; i < elencoPrincipalModel.size(); i++) {
                f.adicionarElencoPrincipal(elencoPrincipalModel.get(i));
            }
            for (int i = 0; i < elencoSecundarioModel.size(); i++) {
                f.adicionarElencoSecundario(elencoSecundarioModel.get(i));
            }

            Catalogo.saveFilme(f);
            JOptionPane.showMessageDialog(this, "Filme salvo no catálogo.");
            dispose();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
        }
    }
}
