import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculatrice extends JFrame {
    // Champs de texte pour les opérandes et le résultat
    private JTextField champNombre1;
    private JTextField champNombre2;
    private JTextField champResultat;
    private JButton boutonAddition;

    public Calculatrice() {
        // Configuration de la fenêtre principale
        setTitle("Calculatrice Simple");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrer la fenêtre
        // Création des composants
        champNombre1 = new JTextField(10);
        champNombre2 = new JTextField(10);
        champResultat = new JTextField(15);
        champResultat.setEditable(false); // Résultat non modifiable

        boutonAddition = new JButton("Additionner");

        // Gestionnaire d'événements
        boutonAddition.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
           
                    // Lire les nombres des champs de texte
                    double nombre1 = Double.parseDouble(champNombre1.getText());
                    double nombre2 = Double.parseDouble(champNombre2.getText());

                    // Calcul et affichage du résultat
                    double resultat = nombre1 + nombre2;
                    champResultat.setText(String.valueOf(resultat));
                
            }
        });

        // Mise en page
        setLayout(new FlowLayout());
        add(new JLabel("Nombre 1:"));
        add(champNombre1);
        add(new JLabel("Nombre 2:"));
        add(champNombre2);
add(boutonAddition);
        add(new JLabel("Résultat:"));

        add(champResultat);
        setVisible(true);

        
    }

    public static void main(String[] args) {
     
            new Calculatrice();
        }
    }

