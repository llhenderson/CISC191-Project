
import java.awt.Image;
import java.util.HashMap;
public class Player extends Characters {
    private int defeatedEnemies =0;
    private boolean turnOver = false;
    private HashMap<Image,Integer> item_map; 
    private HashMap<String,Integer> healthItems = new HashMap<>();
    public Player() {
        super();
        healthItems.put("Health Item",1);
    }
   
    Player(Player other){
        super(other);
    }
    
    public HashMap<String,Integer> getHealthItems(){
        return healthItems;
    }
    
    public void pickupItem(Block gameItem){
        // if(getHealthItems().containsKey("Health Item")){
        //     getHealthItems().put("Health Item", getHealthItems().get("Health Item") + 1);
        // } else {
        //     getHealthItems().put("Health Item", 1);
        // }
        if(getItems().containsKey(gameItem)){
            getItems().put(gameItem, getItems().get(gameItem) + 1);
        } else {
            getItems().put(gameItem, 1);
        }
    }
    public int getDefeatedEnemies(){
        return defeatedEnemies;
    }
    public void incrementDefeatedEnemies(){
        defeatedEnemies+=1;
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
    public void resetTurn(){
        turnOver = false;
    }
}