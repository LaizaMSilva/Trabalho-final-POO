package apresentacao;

import dados.Catalogo;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.List;

public class MenuPrincipal extends JFrame {
    private JTextArea output;

    public MenuPrincipal() {
        super("CATALOG - Apresentação");
        setSize(700, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Título
        JLabel title = new JLabel("CATALOG", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        add(title, BorderLayout.NORTH);

        // Painel com botões
        JPanel center = new JPanel(new GridLayout(2, 2, 12, 12));
        center.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JButton btnAdd = new JButton("Adicionar");
        JButton btnRemove = new JButton("Excluir");
        JButton btnList = new JButton("Lista");
        JButton btnListDetail = new JButton("Lista Detalhada");

        center.add(btnAdd);
        center.add(btnRemove);
        center.add(btnList);
        center.add(btnListDetail);

        add(center, BorderLayout.WEST);

        // Área de saída
        output = new JTextArea();
        output.setEditable(false);
        JScrollPane sp = new JScrollPane(output);
        sp.setBorder(BorderFactory.createTitledBorder("Saída"));
        add(sp, BorderLayout.CENTER);

        // Botão logout
        JPanel south = new JPanel();
        JButton btnLogout = new JButton("Log out");
        btnLogout.setBackground(Color.RED);
        btnLogout.setForeground(Color.WHITE);
        south.add(btnLogout);
        add(south, BorderLayout.SOUTH);

        // Ações dos botões
        btnAdd.addActionListener(e -> abrirDialogoCategoria(true));
        btnRemove.addActionListener(e -> abrirDialogoRemocao());
        btnList.addActionListener(e -> listarPorCategoria(false));
        btnListDetail.addActionListener(e -> listarPorCategoria(true));
        btnLogout.addActionListener(e -> {
            TelaLogin l = new TelaLogin();
            l.setVisible(true);
            dispose();
        });
    }

    private void abrirDialogoCategoria(boolean adicionar) {
        String[] options = {"Filme", "Série", "Episódio"};
        int escolha = JOptionPane.showOptionDialog(this, "Escolha categoria", "Categoria",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

        if (escolha == -1) return;

        switch (escolha) {
            case 0 -> { if (adicionar) new AdicionarFilme(this).setVisible(true); }
            case 1 -> { if (adicionar) new AdicionarSerie(this).setVisible(true); }
            case 2 -> { if (adicionar) new AdicionarEpisodio(this).setVisible(true); }
        }
    }

    private void abrirDialogoRemocao() {
        String[] options = {"Filme", "Série", "Episódio"};
        int escolha = JOptionPane.showOptionDialog(this, "Qual categoria deseja excluir?", "Excluir",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        if (escolha == -1) return;

        String categoria = options[escolha].toLowerCase();
        String titulo = JOptionPane.showInputDialog(this, "Digite o título a ser removido:");
        if (titulo == null || titulo.trim().isEmpty()) return;

        try {
            Catalogo.removeItem(categoria, titulo);
            output.setText("Item '" + titulo + "' removido (se existia) do catálogo.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Erro ao remover: " + ex.getMessage());
        }
    }

    private void listarPorCategoria(boolean detalhado) {
        String[] options = {"Filme", "Série", "Episódio"};
        int escolha = JOptionPane.showOptionDialog(this, "Qual categoria deseja listar?", "Listar",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        if (escolha == -1) return;

        String categoria = options[escolha].toLowerCase();

        try {
            List<String> items = Catalogo.collectByCategory(categoria);
            if (items.isEmpty()) {
                output.setText("Nenhum item encontrado na categoria: " + categoria);
                return;
            }

            StringBuilder sb = new StringBuilder();

            for (String item : items) {
                if (detalhado) {
                    sb.append(item).append("\n\n");
                } else {
                    String titulo = "", genero = "", ano = "", duracao = "", temporadas = "", numeroEp = "", serieEp = "";

                    String[] linhas = item.split("\n");
                    for (String linha : linhas) {
                        String l = linha.toLowerCase();
                        if (l.startsWith("título:") || l.startsWith("titulo:")) {
                            titulo = linha.substring(linha.indexOf(":") + 1).trim();
                        } else if (l.startsWith("gênero:") || l.startsWith("genero:")) {
                            genero = linha.substring(linha.indexOf(":") + 1).trim();
                        } else if (l.startsWith("ano")) {
                            ano = linha.substring(linha.indexOf(":") + 1).trim();
                        } else if (l.startsWith("duração:") || l.startsWith("duracao:")) {
                            duracao = linha.substring(linha.indexOf(":") + 1).trim();
                        } else if (l.startsWith("temporadas:")) {
                            temporadas = linha.substring(linha.indexOf(":") + 1).trim();
                        } else if (l.startsWith("número do episódio:") || l.startsWith("numero do episodio:")) {
                            numeroEp = linha.substring(linha.indexOf(":") + 1).trim();
                        } else if (l.startsWith("série:")) {
                            serieEp = linha.substring(linha.indexOf(":") + 1).trim();
                        }
                    }

                    sb.append("Título: ").append(titulo);
                    if (!genero.isEmpty()) sb.append(" | Gênero: ").append(genero);
                    if (!temporadas.isEmpty()) sb.append(" | Temporadas: ").append(temporadas);
                    if (!numeroEp.isEmpty()) sb.append(" | Ep: ").append(numeroEp);
                    if (!serieEp.isEmpty()) sb.append(" | Série: ").append(serieEp);
                    if (!ano.isEmpty()) sb.append(" | Ano: ").append(ano);
                    if (!duracao.isEmpty()) sb.append(" | Duração: ").append(duracao);
                    sb.append("\n");
                }
            }

            output.setText(sb.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao ler catálogo: " + ex.getMessage());
        }
    }


}
