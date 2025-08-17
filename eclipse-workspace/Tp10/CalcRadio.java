import javax.swing.*;
import java.awt.event.*;

public class CalcRadio {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculatrice Avancée");
        frame.setSize(400, 400);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); 

        JLabel t1 = new JLabel("Operand 1:");
        t1.setBounds(50, 20, 100, 30);
        frame.add(t1);

        JTextField champ1 = new JTextField();
        champ1.setBounds(150, 20, 80, 30);
        frame.add(champ1);

        JLabel t2 = new JLabel("Operand 2:");
        t2.setBounds(50, 60, 100, 30);
        frame.add(t2);

        JTextField champ2 = new JTextField();
        champ2.setBounds(150, 60, 80, 30);
        frame.add(champ2);


        JTextField champResultat = new JTextField();
        champResultat.setBounds(150, 150, 100, 30);
        champResultat.setEditable(false); 
        frame.add(champResultat);

        

        JRadioButton boutonAddition = new JRadioButton("Addition");
        JRadioButton boutonSoustraction = new JRadioButton("Soustraction");
        JRadioButton boutonMultiplication = new JRadioButton("Multiplication");
        JRadioButton boutonDivision = new JRadioButton("Division");

        ButtonGroup groupeOperations = new ButtonGroup();
        groupeOperations.add(boutonAddition);
        groupeOperations.add(boutonSoustraction);
        groupeOperations.add(boutonMultiplication);
        groupeOperations.add(boutonDivision);

        boutonAddition.setSelected(true);

        
        JPanel panneauBoutons = new JPanel();
        panneauBoutons.setBounds(50, 100, 100,200); 
        frame.add(panneauBoutons);
        panneauBoutons.add(boutonAddition);
        panneauBoutons.add(boutonSoustraction);
        panneauBoutons.add(boutonMultiplication);
        panneauBoutons.add(boutonDivision);

        JButton boutonCalculer = new JButton("Calculer");
        boutonCalculer.setBounds(150, 230, 120, 30);
        frame.add(boutonCalculer);

        boutonCalculer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            
                    double nombre1 = Double.parseDouble(champ1.getText());
                    double nombre2 = Double.parseDouble(champ2.getText());
                    double resultat = 0;

                    if (boutonAddition.isSelected()) {
                        resultat = nombre1 + nombre2;
                    } else if (boutonSoustraction.isSelected()) {
                        resultat = nombre1 - nombre2;
                    } else if (boutonMultiplication.isSelected()) {
                        resultat = nombre1 * nombre2;
                    } else if (boutonDivision.isSelected()) {
                        if (nombre2 != 0) {
                            resultat = nombre1 / nombre2;
                        } 
                    }

                    champResultat.setText(String.valueOf(resultat));
                } 
            
        });
    }
}
