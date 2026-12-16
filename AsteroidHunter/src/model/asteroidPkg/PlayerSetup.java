
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;




    
public class PlayerSetup extends JPanel{
    private String name;
    private String gender;
    private App parent;


    PlayerSetup(App parent){
        this.parent = parent;

        setLayout(new BorderLayout());
        ImagePanel backgroundPanel = new ImagePanel("../resources/Space.png");
        backgroundPanel.setLayout(new BorderLayout());
        JLabel title = new JLabel("Asteroid Hunters");
        title.setForeground(new Color(90, 225, 255));
        title.setFont(new Font("Arial", Font.BOLD, 64));
        title.setHorizontalAlignment(JLabel.CENTER);
        JPanel centerPanel = new JPanel(new GridLayout(0,1,0,8));
        centerPanel.setOpaque(false);
        
        JPanel namePanel = new JPanel(new GridLayout(0,1,0,8));
        namePanel.setOpaque(false);
        centerPanel.add(namePanel);
        JLabel nameLabel = new JLabel("Enter your name:");
        nameLabel.setHorizontalAlignment(JLabel.CENTER);
        nameLabel.setForeground(new Color(240, 248, 255));
        nameLabel.setFont(new Font("Arial", Font.BOLD, 50));
        JTextField nameField = new JTextField(15);
        nameField.setHorizontalAlignment(JTextField.CENTER);
        nameField.setFont(new Font("Arial", Font.BOLD, 24));
        nameField.setBackground(new Color(18, 34, 56));
        //nameField.setForeground(new Color(240, 248, 255));
        //nameField.setCaretColor(new Color(90, 225, 255));
        JPanel characterSelection = new JPanel();
        java.net.URL imageUrl = getClass().getResource("/model/resources/character-select-male.png");
        if(imageUrl == null) {
            throw new IllegalStateException("Character file not found");
        }
        java.net.URL imageUrlFemale = getClass().getResource("model/resources/character-select-female.png");
        if(imageUrlFemale == null) {
            throw new IllegalStateException("Character file not found");
        }
        ImageIcon maleImage = new ImageIcon(imageUrl);
        Image scaledMale = maleImage.getImage().getScaledInstance(180,270,Image.SCALE_SMOOTH);

        ImageIcon femaleImage = new ImageIcon(imageUrlFemale);

        Image scaledFemale = femaleImage.getImage().getScaledInstance(180,270,Image.SCALE_SMOOTH);
        JButton male = new JButton(new ImageIcon(scaledMale));
        male.addActionListener(event ->{
            parent.setSelectedBattleImage("../resources/Battle.png");
            parent.setGender("Male");
        });
        male.setOpaque(false);
        male.setContentAreaFilled(false);
        male.setBorderPainted(false);

        JButton female = new JButton(new ImageIcon(scaledFemale));
        female.addActionListener(event ->{
            parent.setSelectedBattleImage("../resources/Battle_Image2.png");
            parent.setGender("Female");
        });
        female.setOpaque(false);
        female.setContentAreaFilled(false);
        female.setBorderPainted(false);
        characterSelection.add(male);
        characterSelection.add(female);
        characterSelection.setOpaque(false);
        centerPanel.add(characterSelection);
        //characterSelection.add(female);
        JButton submit = new JButton("Submit");
        submit.setFont(new Font("Arial", Font.BOLD, 22));
submit.setForeground(Color.WHITE);
submit.setBackground(new Color(35, 90, 160));
submit.setOpaque(true);
submit.setFocusPainted(false);
submit.setPreferredSize(new Dimension(180, 50));
        submit.addActionListener(e-> {
            parent.playerCreation(nameField.getText());
            
            parent.showCard("Space");
        });
        namePanel.add(nameLabel);
        namePanel.add(nameField);
        backgroundPanel.add(title,BorderLayout.NORTH);
        backgroundPanel.add(centerPanel,BorderLayout.CENTER);
        backgroundPanel.add(submit,BorderLayout.SOUTH);

        // JPanel activePanel = new JPanel(new GridLayout(2,2));
        // activePanel.setPreferredSize(new Dimension(300,200));
        add(backgroundPanel, BorderLayout.CENTER);
    }
}
