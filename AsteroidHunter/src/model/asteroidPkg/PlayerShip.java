import java.awt.Image;
import java.util.HashMap;
import java.util.HashSet;

public class PlayerShip extends AsteroidHunterShip
{
	private Player player;
	private HashMap<String, Integer> health = new HashMap<String, Integer>();
	private final int tileSize = 32;
	private int startX;
	private int startY;
	public boolean defeated = false;
	
	public PlayerShip(Player initPlayer, Image initImage, int initXPos, int initYPos, int initWidth, int initHeight)
	{
		super(initImage, initXPos, initYPos, initWidth, initHeight);
		health.put("Health", 100);
		this.player = initPlayer;
		this.startX = initXPos;
		this.startY = initYPos;
		this.defeated = false;
	}

	public Player getPlayer()
	{
		return this.player;
	}

	public int getHealth()
	{
		return this.health.get("Health");
	}

	public boolean isDefeated()
	{
		return this.defeated;
	}
	public void setPlayer(Player player){
		this.player = player;
	}
	public void move()
	{
		this.x_position += this.velocityX;
		this.y_position += this.velocityY;
	}

	public void updateVelocity()
	{
		if (this.direction == 'U')
		{
			this.velocityX = 0;
			this.velocityY = -tileSize / 12;
		}
		else if (this.direction == 'D')
		{
			this.velocityX = 0;
			this.velocityY = tileSize / 12; 
		}
		else if (this.direction == 'L')
		{
			this.velocityX = -tileSize / 12;
			this.velocityY = 0;
		}
		else if (this.direction == 'R')
		{
			this.velocityX = tileSize / 12;
			this.velocityY = 0;
		}
	}

	public void updateDirection(char direction, HashSet<EnemyShip> enemies, HashSet<Block> asteroids, HashSet<Block> healthItems, HashSet<Block> barriers)
	{
		this.direction = direction;
		updateVelocity();
		move();
		for (Block asteroid : asteroids) 
		{
			if (collision(this, asteroid))
			{
				// Update health of PlayerShip
				int currentHealth = this.getHealth();
				int newHealth = currentHealth - 20;
				this.health.put("Health", newHealth);
				if (newHealth == 0)
				{
					reset();
				}

				// Cease PlayerShip movements
				if (this.direction == 'U') {
					this.y_position -= this.velocityY - tileSize;
				}
				else if (this.direction == 'D') {
					this.y_position -= this.velocityY + tileSize;
				}
				else if (this.direction == 'L') {
					this.x_position -= this.velocityX - tileSize;
				}
				else if (this.direction == 'R') {
					this.x_position -= this.velocityX + tileSize;
				}

				break;
			}
		}
		for (Block barrier : barriers)
		{
			if (collision(this, barrier))
			{
				if (this.direction == 'U') {
					this.y_position -= this.velocityY - tileSize;
				}
				else if (this.direction == 'D') {
					this.y_position -= this.velocityY + tileSize;
				}
				else if (this.direction == 'L') {
					this.x_position -= this.velocityX - tileSize;
				}
				else if (this.direction == 'R') {
					this.x_position -= this.velocityX + tileSize;
				}

				break;
			}
		}
		Block itemCollected = null;
		for (Block healthItem : healthItems) 
		{
			if (collision(this, healthItem))
			{	
				
				itemCollected = healthItem;
				this.addItem(itemCollected);
				player.pickupItem(healthItem);
				
			}
		}
		healthItems.remove(itemCollected);
		for (Block enemy : enemies)
		{
			if (enemyEncounter(enemy))
			{
				this.velocityX = 0;
				this.velocityY = 0;
			}
		}	
	}

	public boolean enemyEncounter(Block enemy)
	{
		return this.x_position < enemy.x_position + enemy.width &&
			   this.x_position + this.width > enemy.x_position &&
			   this.y_position < enemy.y_position + enemy.height &&
			   this.y_position + this.height > enemy.y_position;
	}

	public boolean collision(Block a, Block b)
	{
		return a.x_position < b.x_position + b.width &&
			   a.x_position + a.width > b.x_position &&
			   a.y_position < b.y_position + b.height &&
			   a.y_position + a.height > b.y_position;
	}

	public void reset()
	{
		this.health.put("Health", 100);
		this.x_position = startX; 
		this.y_position = startY;
	}

	public void addItem(Block gameItem)
	{
		player.addItem(gameItem);
	}

}
