import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class App{
	private JFrame frame;
	private static CardLayout cardLayout;
	private static JPanel cards;
	private EnemyCombatant enemy;
	private EnemyCombatant boss;
	
	private PlayerSetup playerSetup;
	private Battle battle;
	private Victory victory;
	private Battle bossBattle;
	private Player player = new Player();
	private BackgroundFrame backgroundFrame;
	private String gender;
	private String selectedBattleImage = "../resources/Battle.png";
	private String bossBattleMaleImage = "../resources/final-boss-with-male.png";
	private String bossBattleFemaleImage = "../resources/final-boss-with-female.png";
	
	private boolean playerCreated = false;
	
	public void setGender(String choice){
		gender = choice;
	}
	public String getGender(){
		return gender;
	}
	public Player getPlayer(){
		return player;
	}
	public void playerCreation(String name){
			playerCreated = true;
			Player newPlayer = new Player();
			newPlayer.setName(name);
			newPlayer.addAttack(new Attacks("Laser Blast",20.0,.3));
			newPlayer.addAttack(new Attacks( "Dagger Slash", 30.0, .2));
			newPlayer.addAttack(new Attacks(  "Grenade Throw", 40.0, .1));

			newPlayer.addSkill(new Skill("Seek Cover",.5,100,"Defense"));
			newPlayer.addSkill(new Skill("Charge attack",.5,100,"Attack"));
			newPlayer.addSkill(new Skill("Focus",.5,100,"Crit Probability"));
			newPlayer.addSkill(new Skill("tbd",.5,-5,"Negative Attack"));
			this.player =  newPlayer;
			this.backgroundFrame.setPlayer(newPlayer);
			}
	public App() {
		frame = new JFrame("Asteroid Hunter");
		cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);


			enemy = new EnemyCombatant();
			
			
			

		
	
			backgroundFrame = new BackgroundFrame("../resources/Space.png",false,player,this);
			battle = new Battle(player,enemy,this);
			victory = new Victory();
		
		playerSetup = new PlayerSetup(this);
            cards.add(battle, "Battle");
			cards.add(backgroundFrame, "Space");
			cards.add(playerSetup,"Setup");
			cards.add(victory,"Victory");
            //cards.add(backgroundFrame, "Space");
			frame.add(cards);

			cardLayout.show(cards, "Setup");
		int rowCount = 23;
		int columnCount = 40; 
		int tileSize = 32;
		int boardWidth = columnCount * tileSize;
		int boardHeight = rowCount * tileSize; 
		
		frame.setSize(boardWidth, boardHeight);
		// frame.setLocationRelativeTo(null);
		//setResizable(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
			
	}



	public void startBattle(EnemyCombatant enemy){
		backgroundFrame.pauseGameLoop();
		if(battle != null){
			battle.cancelBattle();
			cards.remove(battle);
		}

		player.resetTurn();
		battle = new Battle(player,enemy,this);
		if (enemy.getName() == "Vaelthas")
		{
			if (this.gender == "Male")
			{
				battle.setImage(bossBattleMaleImage);
			}
			else
			{
				battle.setImage(bossBattleFemaleImage);
			}
		}
		else
		{
			battle.setImage(selectedBattleImage);
		}
		cards.add(battle, "Battle");
		cards.revalidate();
		cards.repaint();
		cardLayout.show(cards,"Battle");
	}

	public void setSelectedBattleImage(String imagePath) {
		selectedBattleImage = imagePath;
	}

	public void showCard(String cardName) {
		cardLayout.show(cards, cardName);
		if ("Space".equals(cardName)) {
			backgroundFrame.resumeGameLoop();
			SwingUtilities.invokeLater(backgroundFrame::requestGameFocus);
		}
			}
	public void setEnemy(EnemyCombatant newEnemy){
		enemy = newEnemy;
	}

	public static void main(String[] args) {	
		
		new App();
	
	}

}
