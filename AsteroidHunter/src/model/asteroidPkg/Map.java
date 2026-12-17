import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.Timer;
import javax.swing.JProgressBar;


public class Map extends JPanel implements ActionListener, KeyListener {
    private static final long serialVersionUID = 1L;
	// private int rowCount = 21;
	// private int columnCount = 38; 
	private int tileSize = 32;
	private String[] activeMap;
    private Image AsteroidImage;
	private Image BossImage;
	private Image BarrierImage;
	private Image PlayerShipImageUp;
	private Image PlayerShipImageDown;
	private Image PlayerShipImageLeft;
	private Image PlayerShipImageRight;
	private Image HealthItemImage;
	private Image BackgroundImageSpace;
	private Image EnemyShipImageUp;
	private Image EnemyShipImageDown;
	private Image EnemyShipImageRight;
	private Image EnemyShipImageLeft;

	private JProgressBar shipHealthBar;
	
	private App parent;
	
	// A : Asteroid
	// I : Item
	// E : Enemy Ship
	private String[] spaceMap = {
			"XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX",
	        "X         A        A         A        AX",
	        "XA             A    A           I A   AX",
	        "X    A                  A            A X",
	        "X       A    I                      A  X",
	        "X           A                  A       X",
	        "X    A                  A          E   X",
	        "X     E            A               A   X",
	        "X     A                  A             X",
	        "X               A                  A   X",
	        "X                             A        X",
	        "X   A                A               A X",
	        "X   I      A                  A        X",
	        "X                        E             X",
	        "X     A          A       A          A  X",
	        "XA                  A            A     X",
	        "X       A                  A        A  X",
			"X A E                A        I        X",
			"X                             A     A  X",
	        "X     A                  A        E    X",
	        "X      A       A    P     A       A    X",
	        "X   A             A    A             A X",
			"XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX"
	    };
		private String[] bossMap = {
			"XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX",
			"X   A            A     A            A  X",
			"X             A                  A     X",
			"X  A               B                  AX",
			"X    A                            A    X",
			"X           A                  A       X",
			"X    A   A                           A X",
			"X                           A       A  X",
			"X  A                  A                X",
			"X         I A                  A       X",
			"X  A      A           A               AX",
			"X    A                  A           A  X",
			"X            A               A         X",
			"X A          A       A                 X",
			"X     A                            A   X",
			"X      A                I A            X",
			"X   A             A                  A X",
			"X                            A      A  X",
			"X      A      A           A            X",
			"X             A                   A    X",
			"X   A       A      P    A       A      X",
			"X A                  A             A  AX",
			"XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX"
		};		
	int rowCount = spaceMap.length;
	int columnCount = spaceMap[0].length();
	private int boardWidth = columnCount * tileSize;
	private int boardHeight = rowCount * tileSize;
	HashSet<Block> asteroids;
	HashSet<Block> items;
	HashSet<Block> barriers;
	HashSet<EnemyShip> enemyShips;
	PlayerShip playerShip;
	EnemyShip enemyShip;
	Player pilot;
	BossShip bossShip;
	boolean bossMapLoaded = false;
	ArrayList<EnemyCombatant> enemies = new ArrayList<EnemyCombatant>();
	int[][] convertedMap;
	//Need to create Hashsets for PlayerShip, EnemyShip, and Items.
	public void setPlayer(Player player){
		this.pilot = player;
		this.playerShip.setPlayer(player);
	}
	Timer gameLoop;
	
	Map(App parent,Player player) {
			this.parent = parent;
			this.pilot = player;
			setPreferredSize(new Dimension(boardWidth, boardHeight));
			//pulling the image for the space background
			java.net.URL imageUrl = getClass().getResource("resources/Space.png");
			if (imageUrl != null) {
				BackgroundImageSpace = new ImageIcon(imageUrl).getImage();
			}
			addKeyListener(this);
			setFocusable(true);
			shipHealthBar = new JProgressBar(0, 100);
			shipHealthBar.setValue(100);
			shipHealthBar.setStringPainted(true);
			add(shipHealthBar);
			BossImage = new ImageIcon(getClass().getResource("/model/resources/boss_var1.png")).getImage();
			HealthItemImage = new ImageIcon(getClass().getResource("/model/resources/HealthItemImage.png")).getImage();
			AsteroidImage = new ImageIcon(getClass().getResource("/model/resources/Asteroid.png")).getImage();
			PlayerShipImageUp = new ImageIcon(getClass().getResource("/model/resources/spaceship-up.png")).getImage();
			PlayerShipImageDown = new ImageIcon(getClass().getResource("/model/resources/spaceship-down.png")).getImage();
			PlayerShipImageLeft = new ImageIcon(getClass().getResource("/model/resources/spaceship-left.png")).getImage();
			PlayerShipImageRight = new ImageIcon(getClass().getResource("/model/resources/spaceship-right.png")).getImage(); 
			EnemyShipImageUp = new ImageIcon(getClass().getResource("/model/resources/enemyShip-up.png")).getImage();
			EnemyShipImageDown = new ImageIcon(getClass().getResource("/model/resources/enemyShip-down.png")).getImage();
			EnemyShipImageRight = new ImageIcon(getClass().getResource("/model/resources/enemyShip-right.png")).getImage();
			EnemyShipImageLeft = new ImageIcon(getClass().getResource("/model/resources/enemyShip-left.png")).getImage();
			BarrierImage = new ImageIcon(getClass().getResource("/model/resources/barrier.webp")).getImage();

			// May need to change location for call to loadMap() to allow it to update based on player movement/actions.
			activeMap = spaceMap;
			loadMap(activeMap,pilot);
		

			gameLoop = new Timer(60, this);
			gameLoop.start();
	} 

	void pauseGameLoop() {
		gameLoop.stop();
	}

	void resumeGameLoop() {
		if (!gameLoop.isRunning()) {
			gameLoop.start();
		}
	}

	public void loadMap(String[] tileMap, Player pilot) {
		asteroids = new HashSet<Block>();
		items = new HashSet<Block>();
		enemyShips = new HashSet<EnemyShip>();
		barriers = new HashSet<Block>();
		
		//Blocks for other characters can be added here.
		convertedMap = new int[columnCount * tileSize][rowCount * tileSize];
		ArrayList<EnemyCombatant> createdEnemies = new EnemyCreation().getListOfEnemies();
		int nextEnemy = 0;
		for(int r = 0; r < rowCount; r++ ) {
			for(int c=0; c < columnCount; c++) {
				String row = tileMap[r];
				char tileType = row.charAt(c);

				int x = c*tileSize;
				int y = r*tileSize;
				if(tileType == 'A') {
					Block asteroid = new Block(AsteroidImage, x, y, tileSize,tileSize);
					asteroids.add(asteroid);
					convertedMap[x][y] = 1;
					} 
				if(tileType == 'I') {
					Block item = new Block(HealthItemImage, x, y, tileSize, tileSize);
					items.add(item);
					convertedMap[x][y] = 1;
				}
				if(tileType == 'P') {
					playerShip = new PlayerShip(pilot, PlayerShipImageUp, x, y, tileSize, tileSize);
					convertedMap[x][y] = 0;
				}
				if(tileType == ' ') {
					convertedMap[x][y] = 0;
				}
				if(tileType == 'X') {
					Block barrier = new Block(BarrierImage, x, y, tileSize, tileSize);
					barriers.add(barrier);
					convertedMap[x][y] = 1;
				}
				// Use Math.random to give E random set of coordinates
				// Make sure random coords is next to asteroid image
				if (tileMap == spaceMap) {
					if(tileType == 'E') {
					EnemyCombatant combatant = createdEnemies.get(nextEnemy++);
					enemyShip = new EnemyShip(combatant, false, EnemyShipImageDown,x, y, tileSize, tileSize, parent);
					enemyShips.add(enemyShip);
					convertedMap[x][y] = 1;
				}
				}
				else if (tileMap == bossMap) {
					if (tileType == 'B') {
					EnemyCombatant boss = createdEnemies.get(createdEnemies.size() - 1);
					bossShip = new BossShip(boss, true, BossImage, x, y, tileSize * 3, tileSize * 3, parent); 
				}
				}
			}
		}
		//Inserts EnemyCombatants into map 1
		EnemyCreation listOfEnemies = new EnemyCreation();
		ArrayList<EnemyShip> convertedEnemyShip= new ArrayList<>(enemyShips);
		//Inserts the enemyCombatant from list
		//In this case a level 1 enemy
		//convertedEnemyShip.get(0).getEnemies().add(listOfEnemies.getListOfEnemies().get(0));
		//level 2 enemy
		//convertedEnemyShip.get(1).getEnemies().add(listOfEnemies.getListOfEnemies().get(1));
	}
	public void paintComponent(java.awt.Graphics g) {
		super.paintComponent(g);
		draw(g);
	}
	public void draw(java.awt.Graphics g) {
		g.drawImage(playerShip.image, playerShip.x_position, playerShip.y_position, playerShip.width, playerShip.height, null);
		for(Block asteroid : asteroids) {
			g.drawImage(asteroid.image, asteroid.x_position, asteroid.y_position, asteroid.width, asteroid.height, null);
		}
		for(Block item : items) {
			g.drawImage(item.image, item.x_position, item.y_position, item.width, item.height, null);
		}
		for(Block barrier : barriers) {
			g.drawImage(barrier.image, barrier.x_position, barrier.y_position, barrier.width, barrier.height, null);
		}
		if (activeMap == spaceMap)
		{
			for(EnemyShip enemyShip : enemyShips) {
				if (enemyShip.visible && enemyShip.getEnemies().getStats().get("Health") > 0.0) {
					g.drawImage(enemyShip.image, enemyShip.x_position, enemyShip.y_position, enemyShip.width, enemyShip.height, null);
			}
		}
		}
		else if (activeMap == bossMap)
		{
			g.drawImage(bossShip.image, bossShip.x_position, bossShip.y_position, bossShip.width, bossShip.height, null);
		}
	}
    @Override 
	public void actionPerformed(ActionEvent e) {
		if(!bossMapLoaded && pilot.getDefeatedEnemies() >= 5){
			bossMapLoaded = true;
			activeMap = bossMap;
			loadMap(activeMap,pilot);
		}
		playerShip.move();
		for (EnemyShip enemyShip : enemyShips)
		{
			if(enemyShip.getEnemies().getStats().get("Health") > 0) 
			{
				char newDir = enemyShip.chasePlayerShip(convertedMap, playerShip);
				if(newDir =='U') {
					enemyShip.image = EnemyShipImageUp;
				}else if(newDir =='D') {
					enemyShip.image = EnemyShipImageDown;
				}else if(newDir =='R') {
					enemyShip.image = EnemyShipImageRight;
				}else if(newDir =='L') {
					enemyShip.image = EnemyShipImageLeft;
				}
				enemyShip.updateDirection(newDir);
				for (Block asteroid : asteroids)
				{
					if (enemyShip.collision(enemyShip, asteroid))
					{
				    	if (enemyShip.direction == 'U') {
				    		enemyShip.y_position -= enemyShip.velocityY;
				        }
				        else if (enemyShip.direction == 'D') {
					        enemyShip.y_position -= enemyShip.velocityY;
				        }
				        else if (enemyShip.direction == 'L') {
					       	enemyShip.x_position -= enemyShip.velocityX;
				        }
				        else if (enemyShip.direction == 'R') {
					       	enemyShip.x_position -= enemyShip.velocityX;
				        }
					}
				}
				repaint();
			}
		}
		if (activeMap == bossMap)
		{
			bossShip.initiateBattle(playerShip, parent);
		}
		repaint();
	}

	@Override
	public void keyTyped(KeyEvent e) {
		
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_UP) {
			playerShip.updateDirection('U', enemyShips, asteroids, items, barriers);
			this.shipHealthBar.setValue(playerShip.getHealth());
		}else if(e.getKeyCode() == KeyEvent.VK_DOWN) {
			playerShip.updateDirection('D', enemyShips, asteroids, items, barriers);
			this.shipHealthBar.setValue(playerShip.getHealth());
		}else if(e.getKeyCode() == KeyEvent.VK_LEFT) {
			playerShip.updateDirection('L', enemyShips, asteroids, items, barriers);
			this.shipHealthBar.setValue(playerShip.getHealth());
		}else if(e.getKeyCode() == KeyEvent.VK_RIGHT) {
			playerShip.updateDirection('R', enemyShips, asteroids, items, barriers);
			this.shipHealthBar.setValue(playerShip.getHealth());
		}
		if(playerShip.direction =='U') {
			playerShip.image = PlayerShipImageUp;
		}else if(playerShip.direction =='D') {
			playerShip.image = PlayerShipImageDown;
		}else if(playerShip.direction =='R') {
			playerShip.image = PlayerShipImageRight;
		}else if(playerShip.direction =='L') {
			playerShip.image = PlayerShipImageLeft;
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		if(e.getKeyCode() == KeyEvent.VK_UP) {
			playerShip.velocityX = 0;
			playerShip.velocityY = 0;
		}else if(e.getKeyCode() == KeyEvent.VK_DOWN) {
			playerShip.velocityX = 0;
			playerShip.velocityY = 0;
		}else if(e.getKeyCode() == KeyEvent.VK_LEFT) {
			playerShip.velocityX = 0;
			playerShip.velocityY = 0;
		}else if(e.getKeyCode() == KeyEvent.VK_RIGHT) {
			playerShip.velocityX = 0;
			playerShip.velocityY = 0;
		}
	}
}