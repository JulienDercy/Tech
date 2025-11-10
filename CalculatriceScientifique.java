import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatriceScientifique extends JFrame implements ActionListener {
    private JTextField affichage;
    private double resultat = 0;
    private String operateur = "=";
    private boolean debutNombre = true;
    
    public CalculatriceScientifique() {
        setTitle("Calculatrice Scientifique");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));
        
        // Affichage
        affichage = new JTextField("0");
        affichage.setFont(new Font("Arial", Font.BOLD, 24));
        affichage.setHorizontalAlignment(JTextField.RIGHT);
        affichage.setEditable(false);
        affichage.setBackground(Color.WHITE);
        add(affichage, BorderLayout.NORTH);
        
        // Panel principal pour les boutons
        JPanel panelBoutons = new JPanel();
        panelBoutons.setLayout(new GridLayout(7, 5, 5, 5));
        
        // Définition des boutons
        String[] boutons = {
            "sin", "cos", "tan", "log", "ln",
            "√", "x²", "xʸ", "1/x", "π",
            "7", "8", "9", "DEL", "AC",
            "4", "5", "6", "×", "÷",
            "1", "2", "3", "+", "-",
            "0", ".", "±", "=", "e",
            "(", ")", "n!", "exp", "%"
        };
        
        // Création des boutons
        for (String texte : boutons) {
            JButton bouton = new JButton(texte);
            bouton.setFont(new Font("Arial", Font.PLAIN, 16));
            bouton.addActionListener(this);
            
            // Couleurs différentes pour les types de boutons
            if (texte.matches("[0-9.]")) {
                bouton.setBackground(new Color(240, 240, 240));
            } else if (texte.matches("[+\\-×÷=]")) {
                bouton.setBackground(new Color(255, 159, 64));
                bouton.setForeground(Color.WHITE);
            } else if (texte.equals("AC") || texte.equals("DEL")) {
                bouton.setBackground(new Color(255, 99, 71));
                bouton.setForeground(Color.WHITE);
            } else {
                bouton.setBackground(new Color(100, 149, 237));
                bouton.setForeground(Color.WHITE);
            }
            
            panelBoutons.add(bouton);
        }
        
        add(panelBoutons, BorderLayout.CENTER);
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        
        try {
            if (cmd.matches("[0-9]")) {
                if (debutNombre) {
                    affichage.setText(cmd);
                } else {
                    affichage.setText(affichage.getText() + cmd);
                }
                debutNombre = false;
            } else if (cmd.equals(".")) {
                if (debutNombre) {
                    affichage.setText("0.");
                } else if (!affichage.getText().contains(".")) {
                    affichage.setText(affichage.getText() + ".");
                }
                debutNombre = false;
            } else if (cmd.equals("AC")) {
                affichage.setText("0");
                resultat = 0;
                operateur = "=";
                debutNombre = true;
            } else if (cmd.equals("DEL")) {
                String texte = affichage.getText();
                if (texte.length() > 1) {
                    affichage.setText(texte.substring(0, texte.length() - 1));
                } else {
                    affichage.setText("0");
                    debutNombre = true;
                }
            } else if (cmd.equals("±")) {
                double valeur = Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(-valeur));
            } else if (cmd.equals("√")) {
                double valeur = Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(Math.sqrt(valeur)));
                debutNombre = true;
            } else if (cmd.equals("x²")) {
                double valeur = Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(valeur * valeur));
                debutNombre = true;
            } else if (cmd.equals("1/x")) {
                double valeur = Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(1.0 / valeur));
                debutNombre = true;
            } else if (cmd.equals("sin")) {
                double valeur = Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(Math.sin(Math.toRadians(valeur))));
                debutNombre = true;
            } else if (cmd.equals("cos")) {
                double valeur = Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(Math.cos(Math.toRadians(valeur))));
                debutNombre = true;
            } else if (cmd.equals("tan")) {
                double valeur = Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(Math.tan(Math.toRadians(valeur))));
                debutNombre = true;
            } else if (cmd.equals("log")) {
                double valeur = Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(Math.log10(valeur)));
                debutNombre = true;
            } else if (cmd.equals("ln")) {
                double valeur = Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(Math.log(valeur)));
                debutNombre = true;
            } else if (cmd.equals("π")) {
                affichage.setText(String.valueOf(Math.PI));
                debutNombre = true;
            } else if (cmd.equals("e")) {
                affichage.setText(String.valueOf(Math.E));
                debutNombre = true;
            } else if (cmd.equals("exp")) {
                double valeur = Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(Math.exp(valeur)));
                debutNombre = true;
            } else if (cmd.equals("n!")) {
                int valeur = (int) Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(factorielle(valeur)));
                debutNombre = true;
            } else if (cmd.equals("%")) {
                double valeur = Double.parseDouble(affichage.getText());
                affichage.setText(String.valueOf(valeur / 100));
                debutNombre = true;
            } else if (cmd.matches("[+\\-×÷xʸ]") || cmd.equals("=")) {
                double valeur = Double.parseDouble(affichage.getText());
                calculer(valeur);
                operateur = cmd;
                debutNombre = true;
            }
        } catch (Exception ex) {
            affichage.setText("Erreur");
            debutNombre = true;
        }
    }
    
    private void calculer(double n) {
        switch (operateur) {
            case "+":
                resultat += n;
                break;
            case "-":
                resultat -= n;
                break;
            case "×":
                resultat *= n;
                break;
            case "÷":
                resultat /= n;
                break;
            case "xʸ":
                resultat = Math.pow(resultat, n);
                break;
            case "=":
                resultat = n;
                break;
        }
        affichage.setText(String.valueOf(resultat));
    }
    
    private long factorielle(int n) {
        if (n < 0) throw new IllegalArgumentException("Nombre négatif");
        if (n == 0 || n == 1) return 1;
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatriceScientifique());
    }
}