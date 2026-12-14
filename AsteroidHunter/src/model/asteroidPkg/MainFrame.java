// import java.awt.CardLayout;
// import javax.swing.JFrame;
// import javax.swing.JPanel;
// public class MainFrame extends JFrame {
//     private CardLayout cardLayout;
//     private JPanel cards;
//     public MainFrame() {
//         cardLayout = new CardLayout();
//         cards = new JPanel(cardLayout);
//         EnemyCombatant enemy = new EnemyCombatant();
// 			Player player = new Player();
// 			player.setName("Phil");
// 			player.addAttack(new Attacks("Laser Blast",20.0,.3));
// 			player.addAttack(new Attacks( "Dagar Slash", 30.0, .2));
// 			player.addAttack(new Attacks(  "Grenade Throw", 40.0, .1));
// 			enemy.addAttack(new Attacks("Laser Blast",20.0,.3));
// 			enemy.setName("Evil Bob");
			
// 			Battle battlePanel = new Battle(player,enemy,this);
//             BackgroundFrame backgroundFramePanel = new BackgroundFrame("../resources/Space.png",false,player,this);

//             cards.add(battlePanel, "Battle");
//             cards.add(backgroundFramePanel, "Space");

            
//     }
// }