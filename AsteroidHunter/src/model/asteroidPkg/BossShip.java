import java.awt.Image;

public class BossShip extends EnemyShip
{
    BossShip(EnemyCombatant initBoss, boolean initVisible, Image initImage, int initXPos, int initYPos, int initWidth, int initHeight, App parent)
    {
        super(initBoss, initVisible, initImage, initXPos, initYPos, initWidth, initHeight, parent);
    }
}
