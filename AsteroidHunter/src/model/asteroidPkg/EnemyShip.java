import java.util.ArrayList;
import java.awt.Image;

public class EnemyShip extends AsteroidHunterShip
{
	private ArrayList<EnemyCombatant> enemies;
	private int startX; // xPos of asteroid
	private int startY; // yPos of asteroid
	private final int tileSize = 32;
	public boolean visible = true;
	
	public EnemyShip(ArrayList<EnemyCombatant> initEnemies, boolean initVisible, Image initImage, int initXPos, int initYPos, int initWidth, int initHeight)
	{
		super(initImage, initXPos, initYPos, initWidth, initHeight);
		this.enemies = initEnemies;
		this.visible = initVisible;
		this.startX = initXPos;
		this.startY = initYPos;
	}

	public ArrayList<EnemyCombatant> getEnemies()
	{
		return this.enemies;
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
			System.out.println("Target encountered");
			return 'D';
		}
		// if (Math.abs(targetShip.x_position - this.x_position) < 5 || Math.abs(targetShip.y_position - this.y_position) < 5)
		// {
			
		// 	//updateDirection(currentDir);
		// }
		// return 'D';
		//this.visible = false;
		// initiate battle
		this.visible = true;
		Astar.Pair enemyPair = new Astar.Pair(this.x_position, this.y_position);
		Astar.Pair targetPair = new Astar.Pair(targetShip.x_position, targetShip.y_position);
		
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
}
