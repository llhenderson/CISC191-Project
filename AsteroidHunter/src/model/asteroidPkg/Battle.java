
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridLayout;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.Timer;
import java.util.HashSet;

public class Battle extends JPanel{
    private boolean battle = false;
    private Player player;
    //the players battle defense is based on their defense stat and can get raised or lowered throughout the battle
    private double playerPower;
    private double playerDefense;
    private double playerCritProbability;
    private double enemyPower;
    private double enemyDefense;
    private double enemyCritProbability;
    private boolean active = true;
    private App parent;
    private final List<Timer> pendingTimers = new ArrayList<>();
    // public boolean isActive() {
    //     return active;
    // }
    // public void setActive() {
    //     this.active = true;
    // }
    // public void setInactive() {
    //     this.active = false;
    // 
    public void endOfBattle(JLabel messageLabel,Player player,EnemyCombatant enemy){
        if(player.getStats().get("Health") <= 0){
            messageLabel.setText(enemy.getName() + " has defeated " + player.getName());
        
        }else{
        messageLabel.setText(player.getName() + " has defeated " + enemy.getName());

        boolean levelUp =player.gainExperience(enemy.getExperience());
        
        Timer wait = trackTimer(new Timer(1000, event -> {
                        String endOfBattleText = "<html>" + player.getName() + " Has gained " + enemy.getExperience();
                        if(levelUp){
                            endOfBattleText += "<br>Player has leveled up to " + player.getLevel() + "!" + "</html>";
                        }
                        messageLabel.setText(endOfBattleText);
                        
                        }));
                    wait.setRepeats(false);
                    startTrackedTimer(wait);
        }
        Timer exit = trackTimer(new Timer(5, event -> {
            System.out.println("");
        }));
        exit.setRepeats(false);
        startTrackedTimer(exit);
    }
    private Timer trackTimer(Timer timer){
        pendingTimers.add(timer);
        timer.addActionListener(event -> pendingTimers.remove(timer));
        return timer;
    }

    private void startTrackedTimer(Timer timer){
        if(!pendingTimers.contains(timer)) {
            pendingTimers.add(timer);
        }
        timer.start();
    }


    public String useSkill(Characters target, Skill skill){
        Random random = new Random();
        double number = random.nextDouble();
        if(number >= skill.getSuccessProb()){
            if(skill.getStat() == "Attack") {
                playerPower += skill.getEffect();
                return "Attack Boosted";
            } else if (skill.getStat() == "Defense"){            
                playerDefense += skill.getEffect(); 
                
                return "Defense Boosted";
            } else if (skill.getStat() == "Negative Attack"){
                enemyDefense += skill.getEffect();

                return "Enemy attack decreased";
            } else if(skill.getStat() == "Crit Probability"){
                playerCritProbability += skill.getEffect();
                return "Critical hit probability increased";
            }
        } else {
            return "Skill Failed";
        }
        return null;
    }

    public void cancelBattle() {
        for(Timer timer : pendingTimers) {
            timer.stop();
        }
        pendingTimers.clear();
        player.resetTurn();
    }
    public Battle(Player player,EnemyCombatant enemy,App parent) {
    this.parent = parent;
    this.player = player;
    playerPower = player.getStats().get("Power");
    playerDefense = player.getStats().get("Defense");
    enemyDefense = enemy.getStats().get("Defense");
    enemyPower = enemy.getStats().get("Power");


    setLayout(new BorderLayout());
      //setSize(boardWidth, boardHeight);

        ImagePanel backgroundPanel = new ImagePanel("../resources/Battle.png");
        backgroundPanel.setLayout(new BorderLayout());

        // Panel for text feed back based on actions
        JPanel messagePanel = new JPanel(new BorderLayout());
        messagePanel.setBackground(new Color(25, 25, 112));
        JLabel messageLabel = new JLabel("Choose an action",JLabel.CENTER);
        messageLabel.setFont(new Font("Arial",Font.BOLD,24));
        messageLabel.setForeground(Color.WHITE);
        messagePanel.add(messageLabel,BorderLayout.CENTER);

        //messageLabel.setFont();
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setOpaque(false);

        JPanel topPanel = new JPanel(new GridLayout(1,2));
        topPanel.setOpaque(false);
        //Player Health Panel
        JLabel playerName = new JLabel(player.getName());
        playerName.setFont(new Font("Arial",Font.BOLD,24));
        playerName.setForeground(Color.WHITE);
        int maxHealth = player.getStats().get("Health").intValue();
        JProgressBar playerHP = new JProgressBar(0,player.getStats().get("Max Health").intValue());
        playerHP.setValue(maxHealth);
        playerHP.setStringPainted(true);
        JPanel playerHPPanel = new JPanel(new BorderLayout());
        playerHPPanel.setOpaque(false);
        playerHPPanel.add(playerName,BorderLayout.NORTH);
        playerHPPanel.add(playerHP,BorderLayout.CENTER);
        //Enemy Health Panel
        JLabel enemyName = new JLabel(enemy.getName() + " Level:" + enemy.getStats().get("level"));
        enemyName.setFont(new Font("Arial",Font.BOLD,24));
        enemyName.setForeground(Color.WHITE);
        JProgressBar enemyHP = new JProgressBar(0,enemy.getStats().get("Health").intValue());
        int enemyHealth = enemy.getStats().get("Health").intValue();
        enemyHP.setValue(enemyHealth);
        enemyHP.setStringPainted(true);
        JPanel enemyHPPanel = new JPanel(new BorderLayout());
        enemyHPPanel.setOpaque(false);
        enemyHPPanel.add(enemyName,BorderLayout.NORTH);
        enemyHPPanel.add(enemyHP,BorderLayout.CENTER);
        backgroundPanel.add(topPanel,BorderLayout.NORTH);
        CardLayout cardLayout = new CardLayout();
        JPanel cards = new JPanel(cardLayout);
        cards.setOpaque(false);

        //timer to delay the effect of enemy attack so that the player can see the result of their attack first.
        Timer timer = trackTimer(new Timer(5000, event -> {
                    playerHP.setValue(player.getStats().get("Health").intValue());
                    player.changeTurn();
                    }));
        timer.setRepeats(false);

        Timer timer2 = trackTimer(new Timer(2000, event -> {
                    enemyHP.setValue(enemy.getStats().get("Health").intValue());
                    }));
        timer2.setRepeats(false);

        JPanel options = new JPanel(new GridLayout(2,2));
        GridBagConstraints gbc = new GridBagConstraints();
        topPanel.add(enemyHPPanel);
        JPanel blankPanel = new JPanel();
        blankPanel.setOpaque(false);
        topPanel.add(blankPanel);
        
        options.setOpaque(false);
        //gbc.gridx = 1;
        //gbc.gridy = 0;
        
        Image attackImage = new ImageIcon("../resources/button-attack.png").getImage().getScaledInstance(150, 100, Image.SCALE_SMOOTH);
        JButton attackOption = new JButton(new ImageIcon(attackImage));
        attackOption.setBackground(new Color(12,12,24));
        attackOption.setBorder(BorderFactory.createEmptyBorder());
        options.add(attackOption,gbc);

        

        Image skillImage = new ImageIcon("../resources/button-skills.png").getImage().getScaledInstance(150,100, Image.SCALE_SMOOTH);
        // add skills to boost defense, attack, crit attack chance
        JButton skillOption = new JButton(new ImageIcon(skillImage));
    
        skillOption.setBorder(BorderFactory.createEmptyBorder());
        skillOption.setBackground(new Color(12,12,24));
        options.add(skillOption,gbc);

        //gbc.gridx = 2;
        //gbc.gridy = 1;
        Image itemImage = new ImageIcon("../resources/button-items.png").getImage().getScaledInstance(150,100, Image.SCALE_SMOOTH);
        JButton itemOption = new JButton(new ImageIcon(itemImage));
        itemOption.setBorder(BorderFactory.createEmptyBorder());
        itemOption.setBackground(new Color(12,12,24));
        options.add(itemOption,gbc);

        JPanel inventoryPanel =new JPanel(new GridLayout(0,1));
        for(java.util.Map.Entry<String,Integer> entry : player.getHealthItems().entrySet()){
            JButton healthButton = new JButton("<html><center>" + entry.getKey()+"<br><br>" + entry.getValue());
            healthButton.addActionListener(e -> {
                //player.useItem(player.getHealthItems(),entry.getKey());
                //playerHP.setValue(player.getStats().get("Health").intValue());
                 if(!player.isTurnOver()){
                    player.changeTurn();
                    //messageLabel.setText(useItem(player,skillMove));
                    
                        if(player.useItem(player.getHealthItems(),entry.getKey())){
                            messageLabel.setText("Player uses " +entry.getKey());
                            playerHP.setValue(player.getStats().get("Health").intValue());
                        }else{
                            messageLabel.setText("You don't have this item");
                        }

            
                    
                    // enemy attack

                    
                    startTrackedTimer(timer2);
                    Attacks enemyAttack =enemy.attack(player,enemy.choose_move(player,enemy),playerDefense,enemyPower,0.0);
                    Timer timer3 = trackTimer(new Timer(4000, event -> {
                        messageLabel.setText(enemy.getName() + " attacked with " + enemyAttack.getName());
                        }));
                    timer3.setRepeats(false);
                    startTrackedTimer(timer3);
                    startTrackedTimer(timer);
                    
                    
                }
            });
            inventoryPanel.add(healthButton);
            JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            cardLayout.show(cards,"Options");
        });
        inventoryPanel.add(backButton);
        }
        
        //gbc.gridx = 2;
        //gbc.gridy = 0;
        Image retreatImage = new ImageIcon("../resources/button-retreat.png").getImage().getScaledInstance(150,100, Image.SCALE_SMOOTH);
        JButton retreatOption = new JButton(new ImageIcon(retreatImage));

        retreatOption.addActionListener(e -> {
            messageLabel.setText("Tactical Withdrawal initiated");
            cancelBattle();
            Timer retreatTimer = trackTimer(new Timer(2000, event -> {
                player.getStats().put("Health",player.getStats().get("Max Health"));
                parent.showCard("Space");
                }));
            retreatTimer.setRepeats(false);
            startTrackedTimer(retreatTimer);
        });
        retreatOption.setBorder(BorderFactory.createEmptyBorder());
        retreatOption.setBackground(new Color(12,12,24));

        options.add(retreatOption,gbc);
        //Skill Options
        JPanel skillOptions = new JPanel(new GridLayout(3,1));
        JPanel skills1 = new JPanel(new GridLayout(1,2));
        JPanel skills2 = new JPanel(new GridLayout(1,2));
        skillOptions.add(skills1);
        skillOptions.add(skills2);

        for(int i = 0; i < player.getSkills().size();i++){
            Skill skillMove = player.getSkills().get(i);
            JButton skillButton = new JButton(skillMove.getName());
            skillButton.addActionListener(e-> {
            
            if(!player.isTurnOver()){
                    player.changeTurn();
                    messageLabel.setText(useSkill(player,skillMove));

            
                    
                    // enemy attack
                    startTrackedTimer(timer2);
                    
                    Attacks enemyAttack =enemy.attack(player,enemy.choose_move(player,enemy),playerDefense,enemyPower,0.0);
                    Timer timer3 = trackTimer(new Timer(4000, event -> {
                        messageLabel.setText(enemy.getName() + " attacked with " + enemyAttack.getName());
                        }));
                    timer3.setRepeats(false);
                    startTrackedTimer(timer3);
                    startTrackedTimer(timer);
                    
                    
                }

            });
            if(i < 2){
                skills1.add(skillButton);
            } else {
                skills2.add(skillButton);

            }
        }
    
        
        //Attack Options
        JPanel attackOptions = new JPanel(new GridLayout(3,1));
        //MOVES
        JPanel moves1 = new JPanel(new GridLayout(1,2));
        JPanel moves2 = new JPanel(new GridLayout(1,2));
        attackOptions.add(moves1);
        attackOptions.add(moves2);
        
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            cardLayout.show(cards,"Options");
        });
        attackOptions.add(backButton);
        

        JButton backButtonskills = new JButton("Back");
        backButtonskills.addActionListener(e -> {
            cardLayout.show(cards,"Options");
        });
        skillOptions.add(backButtonskills);
        //moves1.setOpaque(false);
        


        
        for(int i = 0; i < player.getMoveSet().size(); i++){
            Attacks move = player.getMoveSet().get(i);
            JButton moveButton = new JButton(move.getName());
            
            moveButton.addActionListener(e-> {
                if(player.isTurnOver()){
                    return;
                }
                player.changeTurn();
                Attacks playerAttack = player.attack(enemy,move,enemyDefense,playerPower,playerCritProbability);

                if(player.wonBattle(player,enemy)){
                    //Cleanup
                    playerPower = 0;
                    playerDefense = 0;
                    playerCritProbability = 0;
                    enemyPower = 0;
                    enemyDefense = 0;
                    enemyCritProbability = 0;
                    active = true;


                    
                    //change background panel to asteroid belt.
                    enemyHP.setValue(enemy.getStats().get("Health").intValue());
                    endOfBattle(messageLabel, player, enemy);
                    Timer timerSpace = trackTimer(new Timer(4000, event2 -> {
                        player.getStats().put("Health",player.getStats().get("Max Health"));
                        parent.showCard("Space");
                    }));
                    timerSpace.setRepeats(false);
                    startTrackedTimer(timerSpace);

                // } else if(player.getStats().get("Health") <= 0){
                //      //Cleanup
                //     playerPower = 0;
                //     playerDefense = 0;
                //     playerCritProbability = 0;
                //     enemyPower = 0;
                //     enemyDefense = 0;
                //     enemyCritProbability = 0;
                //     active = true;

                //     endOfBattle(messageLabel,player,enemy);

                //     Timer timerSpace = trackTimer(new Timer(4000, event2 -> {
                //         parent.showCard("Space");
                //     }));
                //     timerSpace.setRepeats(false);
                //     startTrackedTimer(timerSpace);
                }
                
                
                else{
                    
                    // enemy attack
                    
                    messageLabel.setText(player.getName() + " attacked with " + playerAttack.getName());
                    startTrackedTimer(timer2);
                    
                    Attacks enemyAttack =enemy.attack(player,enemy.choose_move(player,enemy),playerDefense,enemyPower,0.0);
                    Timer timer3 = trackTimer(new Timer(4000, event -> {
                        messageLabel.setText(enemy.getName() + " attacked with " + enemyAttack.getName());

                        if(player.getStats().get("Health") <= 0){
                        
                     //Cleanup
                    playerPower = 0;
                    playerDefense = 0;
                    playerCritProbability = 0;
                    enemyPower = 0;
                    enemyDefense = 0;
                    enemyCritProbability = 0;
                    active = true;

                    endOfBattle(messageLabel,player,enemy);

                    Timer timerSpace = trackTimer(new Timer(4000, event2 -> {
                        player.getStats().put("Health",player.getStats().get("Max Health"));
                        parent.showCard("Space");
                    }));
                    timerSpace.setRepeats(false);
                    startTrackedTimer(timerSpace);
                }
                        }));
                    timer3.setRepeats(false);
                    startTrackedTimer(timer3);
                    startTrackedTimer(timer);
                    
                }
            });
            if(i < 2){
                moves1.add(moveButton);
            } else {
                moves2.add(moveButton);
            }
        }
        cards.add(options,"Options");
        skillOption.addActionListener(e -> {
            cardLayout.show(cards,"Skill");
        });
        attackOption.addActionListener(e -> {
            cardLayout.show(cards,"Moves");
        });
        itemOption.addActionListener(e ->{
            cardLayout.show(cards,"Inventory");
        });
        cards.add(attackOptions,"Moves");
        cards.add(skillOptions,"Skill");
        cards.add(inventoryPanel,"Inventory");

        bottomPanel.add(playerHPPanel,BorderLayout.NORTH);
        
        JPanel leftBottomPanel = new JPanel(new BorderLayout());
        leftBottomPanel.setOpaque(false);
        leftBottomPanel.add(cards,BorderLayout.CENTER);

        JPanel rightBottomPanel = new JPanel(new BorderLayout());
        rightBottomPanel.setOpaque(false);
        rightBottomPanel.add(messagePanel,BorderLayout.CENTER);
        JPanel bottomSplitPanel = new JPanel(new GridLayout(1,2));
        bottomSplitPanel.setOpaque(false);
        bottomSplitPanel.add(leftBottomPanel);
        bottomSplitPanel.add(rightBottomPanel);
        bottomPanel.add(bottomSplitPanel,BorderLayout.SOUTH);
        backgroundPanel.add(bottomPanel,BorderLayout.SOUTH);
        add(backgroundPanel, BorderLayout.CENTER);
        // setContentPane(backgroundPanel);
        // setLocationRelativeTo(null);
     }
    

}