import javax.swing.*;
import java.awt.event.*;

public class Calculatrice {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculatrice d'Addition");
        frame.setSize(400, 300);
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
        t2.setBounds(50, 80, 80, 30);
        frame.add(t2);

        JTextField champ2 = new JTextField();
        champ2.setBounds(150, 80, 80, 30);
        frame.add(champ2);
        
        
        

        JButton boutonAddition = new JButton("Additionner");
        boutonAddition.setBounds(130, 200, 120, 30);
       frame.add(boutonAddition);
       
       

       JLabel t3 = new JLabel("Resultat:");
       t3.setBounds(50, 120, 100, 30);
       frame.add(t3);

        JTextField champResultat = new JTextField();
        champResultat.setBounds(140, 120, 100, 30);
        champResultat.setEditable(false); 
        frame.add(champResultat);
        
        
        boutonAddition.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
                    double nombre1 = Double.parseDouble(champ1.getText());
                    double nombre2 = Double.parseDouble(champ2.getText());
                    double resultat = nombre1 + nombre2;
                    champResultat.setText(String.valueOf(resultat));
               
            }
        }
        
        		
        		
        		);

        
    }
}