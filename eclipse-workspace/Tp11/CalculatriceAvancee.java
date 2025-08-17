import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
// CalculatriceAvancee est une Frame qui implémente ActionListener et KeyListener
public class CalculatriceAvancee extends JFrame implements ActionListener ,KeyListener{
private JTextField affichage; // Zone d'affichage du nombre en cours
private JTextArea historique; // Zone d'affichage de l'historique des opérations
private String operateur = ""; // Opérateur actuel (+, -, *, /)
private double num1 = 0; // Premier nombre saisi
private boolean startNewNumber = true; 
// Configuration de la fenêtre principale
public CalculatriceAvancee (){
    setTitle("Calculatrice Avancée");

// Titre : Taille de la Frame 400 par 500
    setSize(400,500);
    setVisible(true);

// Quitter l’application lors de la fermeture
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// Placer la frame au centre de l’écran
    setLocationRelativeTo(null); // <-- Centre la frame sur l'écran
// Utiliser un BorderLayout
    setLayout(new BorderLayout());

    
    
// Configuration du champ d'affichage principal
// Crée un champ de texte pour afficher les chiffres et résultats.
// Le texte initial affiché est "0".
    affichage = new JTextField("0");

    // Définit la police d'écriture :
// - Police : Consolas (police à espacement fixe, pratique pour les chiffres)
// - Style : Gras (BOLD)
// - Taille : 30 points (très lisible)
affichage.setFont(new Font("Consolas", Font.BOLD, 30));
// Aligne le texte à droite dans le champ de texte (comme sur une vraie calculatrice).
affichage.setHorizontalAlignment(SwingConstants.RIGHT);


// Empêche l'utilisateur de modifier manuellement le texte avec la souris ou le clavier (écriture contrôlée par le programme uniquement).
affichage.setEditable(false);
// Définit la couleur de fond du champ d'affichage en noir.
affichage.setBackground(Color.BLACK);

// Définit la couleur du texte en vert (contraste classique style "vieilles calculatrices").

affichage.setForeground(Color.GREEN);
affichage.addKeyListener((KeyListener) this);


// Ajoute le champ d'affichage en haut (NORTH) de la fenêtre principale avec le layout BorderLayout.
add(affichage, BorderLayout.NORTH);
// Historique des opérations sous forme de textarea
// Création d'une zone de texte multi-lignes pour afficher l'historique des opérations
historique = new JTextArea();
historique.setEditable(false);
historique.setFont(new Font("Monospaced", Font.PLAIN, 14));
historique.setBackground(Color.LIGHT_GRAY);
JScrollPane scroll = new JScrollPane(historique);
add(scroll, BorderLayout.SOUTH);


// Clavier de la calculatrice
// Création d'un panneau (JPanel) qui contiendra les boutons de la calculatrice
// Utilisation d'un gestionnaire de disposition (layout manager) de type grille (GridLayout)
// GridLayout(5, 4, 5, 5) signifie :
// - 5 lignes
// - 4 colonnes
// - 5 pixels d'espacement horizontal entre les boutons
// - 5 pixels d'espacement vertical entre les boutons
JPanel clavier = new JPanel(new GridLayout(5, 4, 5, 5));

String[] touches = {
"7", "8", "9", "/",
"4", "5", "6", "*",
"1", "2", "3", "-",
"0", ".", "=", "+",
"C", "←", "", ""
};
// Création des boutons
for (String t : touches) {
    if (t.isEmpty()) {
        clavier.add(new JLabel()); // Place vide
    } else {
        JButton bouton = new JButton(t);
        bouton.setFont(new Font("Arial", Font.BOLD, 20));
        bouton.addActionListener((ActionListener) this);
        bouton.setFocusable(false);
        clavier.add(bouton);
    }
}


add(clavier, BorderLayout.CENTER);
// Ajouter le panneau "clavier" au centre de la fenêtre principale
// BorderLayout.CENTER place le clavier au milieu de la fenêtre,
// ce qui donne plus de place aux boutons et un affichage équilibréadd(clavier, BorderLayout.CENTER);

// Permet l'écoute du clavier

addKeyListener(this);
setFocusable(true);
setVisible(true);


}
// Lorsqu'un bouton est cliqué
// e.getActionCommand() retourne le texte (ou l'étiquette) du bouton (ou de la source)
// sur lequel l'utilisateur a cliqué
	 public void actionPerformed(ActionEvent e) {
	        String cmd = e.getActionCommand();
	        handleInput(cmd);
	    }
	    // Gestion des entrées (boutons ou clavier)
 private void handleInput(String cmd) {
	        if (cmd.matches("[0-9]") || cmd.equals(".")) {
	            // Si c'est un chiffre ou un point
	            if (startNewNumber) {
	                affichage.setText(cmd.equals(".") ? "0." : cmd);
	                startNewNumber = false;
	            } else if (!(cmd.equals(".") && affichage.getText().contains("."))) {
	                affichage.setText(affichage.getText() + cmd);
	            }
	        } else if (cmd.matches("[+\\-*/]")) {
	            // Si c'est un opérateur
	            num1 = Double.parseDouble(affichage.getText());
	            operateur = cmd;
	            historique.append(num1 + " " + operateur + "\n");
	            startNewNumber = true;
	        } else if (cmd.equals("=")) {
	            // Si on appuie sur =
	            double num2 = Double.parseDouble(affichage.getText());
	            double res = 0;
	            switch (operateur) {
	                case "+": res = num1 + num2; break;
	                case "-": res = num1 - num2; break;
	                case "*": res = num1 * num2; break;
	                case "/": res = (num2 != 0) ? num1 / num2 : 0; break; // Gestion division par 0
	            }
	            affichage.setText("" + res);
	            historique.append(num2 + " = " + res + "\n\n");
	            startNewNumber = true;
	        } else if (cmd.equals("C")) {
	            // Réinitialiser
	            affichage.setText("0");
	            operateur = "";
	            num1 = 0;
	            startNewNumber = true;
	        } else if (cmd.equals("←")) {
	            // Supprimer un chiffre
	            String txt = affichage.getText();
	            if (txt.length() > 1) {
	                affichage.setText(txt.substring(0, txt.length() - 1));
	            } else {
	                affichage.setText("0");
	                startNewNumber = true;
	            }
	        }
	    }

// Gestion des touches clavier en implémentant l'interface KeyListener
// Cette méthode est appelée quand l'utilisateur tape une touche affichable (lettre, chiffre, symbole)
// Ici, on ne fait rien avec keyTyped, mais elle est nécessaire pour respecter KeyListener

 // Gestion des touches clavier en implémentant l'interface KeyListener
 public void keyTyped(KeyEvent e) {};
 

 public void keyPressed(KeyEvent e) {
     char c = e.getKeyChar();
     if (Character.isDigit(c) || "+-*/.=C".indexOf(c) != -1) {
         handleInput(String.valueOf(c));
     } else if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
         handleInput("←");
     } else if (e.getKeyCode() == KeyEvent.VK_ENTER) {
         handleInput("=");
     }
 }

 public void keyReleased(KeyEvent e) {}


public static void main(String[] args) {
SwingUtilities.invokeLater(() -> new CalculatriceAvancee());}
}