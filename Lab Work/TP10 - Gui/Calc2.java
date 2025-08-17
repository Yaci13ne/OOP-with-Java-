import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class Calc2 extends JFrame {

    private JTextField nombre1Field, nombre2Field;
    private JButton calculerButton;
    private JLabel resultatLabel;

    private JRadioButton additionBtn, soustractionBtn, multiplicationBtn, divisionBtn;
    private ButtonGroup operationsGroup;

    public Calc2() {
        setTitle("Calculatrice Avancée");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        
        
        JPanel inputPanel = new JPanel(new GridLayout(3, 1));
        
        inputPanel.add(new JLabel("Nombre 1:"));
        nombre1Field = new JTextField();
        inputPanel.add(nombre1Field);

        inputPanel.add(new JLabel("Nombre 2:"));
        nombre2Field = new JTextField();
        inputPanel.add(nombre2Field);

        add(inputPanel, BorderLayout.NORTH);

        // === Boutons radio ===
        JPanel operationsPanel = new JPanel();
        operationsPanel.setBorder(BorderFactory.createTitledBorder("Opération"));

        additionBtn = new JRadioButton("Addition");
        soustractionBtn = new JRadioButton("Soustraction");
        multiplicationBtn = new JRadioButton("Multiplication");
        divisionBtn = new JRadioButton("Division");

        operationsGroup = new ButtonGroup();
        operationsGroup.add(additionBtn);
        operationsGroup.add(soustractionBtn);
        operationsGroup.add(multiplicationBtn);
        operationsGroup.add(divisionBtn);

        operationsPanel.add(additionBtn);
        operationsPanel.add(soustractionBtn);
        operationsPanel.add(multiplicationBtn);
        operationsPanel.add(divisionBtn);

        additionBtn.setSelected(true); // par défaut

        add(operationsPanel, BorderLayout.CENTER);

        // === Bouton Calculer et Résultat ===
        JPanel resultPanel = new JPanel(new GridLayout(2, 1));

        calculerButton = new JButton("Calculer");
        resultatLabel = new JLabel("Résultat: ", JLabel.CENTER);

        calculerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double a = Double.parseDouble(nombre1Field.getText());
                    double b = Double.parseDouble(nombre2Field.getText());
                    double resultat = 0;

                    if (additionBtn.isSelected()) {
                        resultat = a + b;
                    } else if (soustractionBtn.isSelected()) {
                        resultat = a - b;
                    } else if (multiplicationBtn.isSelected()) {
                        resultat = a * b;
                    } else if (divisionBtn.isSelected()) {
                        if (b == 0) {
                            resultatLabel.setText("Erreur : Division par zéro !");
                            return;
                        }
                        resultat = a / b;
                    }

                    resultatLabel.setText("Résultat: " + resultat);
                } catch (NumberFormatException ex) {
                    resultatLabel.setText("Erreur : Entrez des nombres valides !");
                }
            }
        });

        resultPanel.add(calculerButton);
        resultPanel.add(resultatLabel);

        add(resultPanel, BorderLayout.SOUTH);

        // Afficher la fenêtre
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calc2());
    }
}
