
import java.util.HashMap;
public class Player extends Characters {
    //private HashMap<Block, Integer> items;
    private boolean turnOver = false;
    private HashMap<String,Integer> items; 

    public Player() {

        super();
    }
   
    Player(Player other){
        super(other);
    }
    
    public void pickupItem(Block gameItem){
        if(getItems().containsKey(gameItem)){
            getItems().put(gameItem, getItems().get(gameItem) + 1);
        } else {
            getItems().put(gameItem, 1);
        }
    }

    public boolean isDefeated()
    {
        HashMap<String, Double> currentStats = this.getStats();
        if (currentStats.get("Health") == 0)
        {
            return true;
        }
        return false;
    }
    public void changeTurn(){
        turnOver = !turnOver;
    }
    public boolean isTurnOver(){
        return turnOver;
    }
}