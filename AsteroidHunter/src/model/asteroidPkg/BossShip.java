import java.awt.Image;

public class BossShip extends EnemyShip
{
    private EnemyCombatant boss;

    BossShip(EnemyCombatant initBoss, boolean initVisible, Image initImage, int initXPos, int initYPos, int initWidth, int initHeight, App parent)
    {
        super(initBoss, initVisible, initImage, initXPos, initYPos, initWidth, initHeight, parent);
        this.boss = initBoss;
    }

    public EnemyCombatant getBoss()
    {
        return this.boss;
    }

    public boolean playerEncounter(PlayerShip target)
	{
		return this.x_position < target.x_position + target.width &&
			   this.x_position + this.width > target.x_position &&
			   this.y_position < target.y_position + target.height &&
			   this.y_position + this.height > target.y_position;
	}

    public void initiateBattle(PlayerShip opponent, App parent)
    {
        if (playerEncounter(opponent))
        {
            parent.startBattle(this.boss);
        }
    }
}
