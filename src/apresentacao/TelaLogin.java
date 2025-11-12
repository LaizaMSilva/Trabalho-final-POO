package apresentacao;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class TelaLogin extends JFrame {
    private JTextField txtUser;
    private JPasswordField txtPass;
    private static final String ARQUIVO_USUARIOS = "usuarios.dat";
    private Map<String, String> usuarios;

    public TelaLogin() {
        super("Login - Catálogo");
        setSize(360, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        usuarios = loadUsuarios();

        JPanel p = new JPanel(new GridLayout(3, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        p.add(new JLabel("Usuário:"));
        txtUser = new JTextField();
        p.add(txtUser);

        p.add(new JLabel("Senha:"));
        txtPass = new JPasswordField();
        p.add(txtPass);

        JButton btnLogin = new JButton("Entrar");
        JButton btnCadastrar = new JButton("Cadastrar");

        JPanel buttons = new JPanel();
        buttons.add(btnLogin);
        buttons.add(btnCadastrar);

        add(p, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> {
            String user = txtUser.getText();
            String pass = new String(txtPass.getPassword());

            if (usuarios.containsKey(user) && usuarios.get(user).equals(pass)) {
                JOptionPane.showMessageDialog(this, "Login realizado com sucesso!");
                MenuPrincipal menu = new MenuPrincipal();
                menu.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuário ou senha incorretos");
            }
        });

        btnCadastrar.addActionListener(e -> {
            String user = JOptionPane.showInputDialog(this, "Digite o novo usuário:");
            if (user == null || user.trim().isEmpty()) return;

            if (usuarios.containsKey(user)) {
                JOptionPane.showMessageDialog(this, "Usuário já existe!");
                return;
            }

            String pass = JOptionPane.showInputDialog(this, "Digite a senha do usuário:");
            if (pass == null || pass.trim().isEmpty()) return;

            usuarios.put(user, pass);
            saveUsuarios();
            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
        });
    }

    private void saveUsuarios() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARQUIVO_USUARIOS))) {
            oos.writeObject(usuarios);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar usuários: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private Map<String, String> loadUsuarios() {
        File f = new File(ARQUIVO_USUARIOS);
        if (!f.exists()) {
            Map<String, String> padrao = new HashMap<>();
            padrao.put("admin", "123");
            return padrao;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (Map<String, String>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaLogin login = new TelaLogin();
            login.setVisible(true);
        });
    }
}
