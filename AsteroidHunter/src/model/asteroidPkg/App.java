import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class App{
	private JFrame frame;
	private static CardLayout cardLayout;
	private static JPanel cards;
	public App() {
		frame = new JFrame("Asteroid Hunter");
		cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);


		EnemyCombatant enemy = new EnemyCombatant();
			Player player = new Player();
			player.setName("Phil");
			player.addAttack(new Attacks("Laser Blast",20.0,.3));
			player.addAttack(new Attacks( "Dagar Slash", 30.0, .2));
			player.addAttack(new Attacks(  "Grenade Throw", 40.0, .1));
			enemy.addAttack(new Attacks("Laser Blast",20.0,.3));
			enemy.setName("Evil Bob");
		Battle battle = new Battle(player,enemy,this);
            BackgroundFrame backgroundFrame = new BackgroundFrame("../resources/Space.png",false,player,this);

            cards.add(battle, "Battle");
			cards.add(backgroundFrame, "Space");
            //cards.add(backgroundFrame, "Space");
			frame.add(cards);

			cardLayout.show(cards, "Battle");
		int rowCount = 21;
		int columnCount = 19; 
		int tileSize = 32;
		int boardWidth = columnCount * tileSize;
		int boardHeight = rowCount * tileSize; 
		
		frame.setSize(boardWidth, boardHeight);
		// frame.setLocationRelativeTo(null);
		//setResizable(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
			
	}
	public void showCard(String cardName) {
				cardLayout.show(cards, cardName);
			}
	
	public static void main(String[] args) {
		

		new App();
		// SwingUtilities.invokeLater(() -> {
		// 	// Used to test certain panels
		// 	// enemy and player are created here to test the battle panel
			
		// 	// if(battle.isActive()) {
		// 	// 	battle.setVisible(true);
		// 	// } else {
        //     // new BackgroundFrame("../resources/Space.png",false, new Player()).setVisible(true);
		// 	// }
		// 	new MainFrame().setVisible(true);
			
		// });
	}

}
