import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatriceAvancee extends JFrame implements ActionListener, KeyListener {
    private JTextField affichage;
    private JTextArea historique;
    private String operateur = "";
    private double num1 = 0;
    private boolean startNewNumber = true;

    public CalculatriceAvancee() {
        // Configuration de la fenêtre principale
        setTitle("Calculatrice avancée");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Champ d'affichage
        affichage = new JTextField("0");
        affichage.setFont(new Font("Consolas", Font.BOLD, 30));
        affichage.setHorizontalAlignment(SwingConstants.RIGHT);
        affichage.setEditable(false);
        affichage.setBackground(Color.BLACK);
        affichage.setForeground(Color.GREEN);
        affichage.addKeyListener(this);
        add(affichage, BorderLayout.NORTH);

        // Historique
        historique = new JTextArea();
        historique.setEditable(false);
        historique.setFont(new Font("Monospaced", Font.PLAIN, 14));
        historique.setBackground(Color.LIGHT_GRAY);
        JScrollPane scroll = new JScrollPane(historique);
        add(scroll, BorderLayout.SOUTH);

        // Clavier
        JPanel clavier = new JPanel(new GridLayout(5, 4, 5, 5));
        String[] touches = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C", "←", "", ""
        };

        for (String t : touches) {
            if (t.isEmpty()) {
                clavier.add(new JLabel());
            } else {
                JButton bouton = new JButton(t);
                bouton.setFont(new Font("Arial", Font.BOLD, 20));
                bouton.addActionListener(this);
                bouton.setFocusable(false);
                clavier.add(bouton);
            }
        }

        add(clavier, BorderLayout.CENTER);
        addKeyListener(this);
        setFocusable(true);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        handleInput(cmd);
    }

    private void handleInput(String cmd) {
        if (cmd.matches("[0-9]") || cmd.equals(".")) {
            if (startNewNumber) {
                affichage.setText(cmd.equals(".") ? "0." : cmd);
                startNewNumber = false;
            } else if (!(cmd.equals(".") && affichage.getText().contains("."))) {
                affichage.setText(affichage.getText() + cmd);
            }
        } else if (cmd.matches("[+\\-*/]")) {
            num1 = Double.parseDouble(affichage.getText());
            operateur = cmd;
            historique.append(num1 + " " + operateur + "\n");
            startNewNumber = true;
        } else if (cmd.equals("=")) {
            double num2 = Double.parseDouble(affichage.getText());
            double res = 0;
            switch (operateur) {
                case "+": res = num1 + num2; break;
                case "-": res = num1 - num2; break;
                case "*": res = num1 * num2; break;
                case "/": res = (num2 != 0) ? num1 / num2 : 0; break;
            }
            affichage.setText("" + res);
            historique.append(num2 + " = " + res + "\n\n");
            startNewNumber = true;
        } else if (cmd.equals("C")) {
            affichage.setText("0");
            operateur = "";
            num1 = 0;
            startNewNumber = true;
        } else if (cmd.equals("←")) {
            String txt = affichage.getText();
            if (txt.length() > 1) {
                affichage.setText(txt.substring(0, txt.length() - 1));
            } else {
                affichage.setText("0");
                startNewNumber = true;
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Non utilisé
    }

    @Override
    public void keyPressed(KeyEvent e) {
        char c = e.getKeyChar();
        if (Character.isDigit(c) || "+-*/.=C".indexOf(c) != -1) {
            handleInput("" + c);
        } else if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
            handleInput("←");
        } else if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            handleInput("=");
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Non utilisé
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatriceAvancee());
    }
}
