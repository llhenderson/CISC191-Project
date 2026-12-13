import java.awt.Image;
import java.util.ArrayList;

public class EnemyShip extends AsteroidHunterShip
{
	private EnemyCombatant enemy;
	private int startX; // xPos of asteroid
	private int startY; // yPos of asteroid
	private final int tileSize = 32;
	private App parent;
	public boolean visible = true;
	
	public EnemyShip(EnemyCombatant initEnemy, boolean initVisible, Image initImage, int initXPos, int initYPos, int initWidth, int initHeight,App parent)
	{
		super(initImage, initXPos, initYPos, initWidth, initHeight);
		this.enemy= initEnemy;
		this.visible = initVisible;
		this.startX = initXPos;
		this.startY = initYPos;
		this.parent = parent;
	}

	public EnemyCombatant getEnemies()
	{
		return this.enemy;
	}

	public void move()
	{
		this.x_position += this.velocityX;
		this.y_position += this.velocityY;
	}
	
	public void move2(int velocityX, int velocityY)
	{
		this.x_position += this.velocityX;
		this.y_position += this.velocityY;
	}

	public void updateVelocity(char direction)
	{
		if (this.direction == 'U')
		{
			this.velocityX = 0;
			this.velocityY = -tileSize / 6; 
		}
		else if (this.direction == 'D')
		{
			this.velocityX = 0;
			this.velocityY = tileSize / 6; 
		}
		else if (this.direction == 'L')
		{
			this.velocityX = -tileSize / 6; 
			this.velocityY = 0;
		}
		else if (this.direction == 'R')
		{
			this.velocityX = tileSize / 6; 
			this.velocityY = 0;
		}
		// else
		// {
		// 	this.velocityX = 0;
		// 	this.velocityY = 0;
		// }
	}

	public void updateDirection(char direction)
	{
		this.direction = direction;
		// updateVelocity();
		// move();
	}

	public boolean playerEncounter(PlayerShip target)
	{
		return this.x_position < target.x_position + target.width &&
			   this.x_position + this.width > target.x_position &&
			   this.y_position < target.y_position + target.height &&
			   this.y_position + this.height > target.y_position;
	}

	public void reset()
	{
		this.x_position = startX;
		this.y_position = startY;
		// Add velocity?
	}

	public char chasePlayerShip(int map[][], PlayerShip targetShip)
	{
		if (targetShip.isDefeated() == true)
		{
			//this.visible = false;
			System.out.println("Target defeated");
			reset();
			return 'D';
		}
		// if (isDefeated())
		// {
		// 	this.visible = false;
		// 	return 'D';
		// }
		if (playerEncounter(targetShip))
		{
			//System.out.println("Target encountered");
			
			parent.setEnemy(this.getEnemies()); 
			parent.startBattle(enemy); 
			reset();
			return 'D';
		}
		
		// return 'D';
		//this.visible = false;
		// initiate battle
		this.visible = true;
		Astar.Pair enemyPair = new Astar.Pair(this.y_position, this.x_position);
		Astar.Pair targetPair = new Astar.Pair(targetShip.y_position, targetShip.x_position);
		
		// Return current direction EnemyShip must be
		char currentDir = Astar.aStarAlgo(map, enemyPair, targetPair);

		return currentDir;
	}

	public boolean isDefeated()
	{
		reset();
		//this.visible = false;
		// Make enemyShip image disappear from screen
		// Make enemyShip explode and leave debris or make it explode and fade away
		return true;
	}
	public boolean collision(Block a, Block asteroid)
	{
		return a.x_position < asteroid.x_position + asteroid.width &&
			   a.x_position + a.width > asteroid.x_position &&
			   a.y_position < asteroid.y_position + asteroid.height &&
			   a.y_position + a.height > asteroid.y_position;
	}
}
