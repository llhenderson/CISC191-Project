import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
public abstract class Characters {
    private String name;
    private ArrayList<Attacks> moveSet;
    private HashMap<String, Double> stats;
    private HashMap<Block, Integer> items;
    //Basic attack for all characters.
    public Characters(String name, ArrayList<Attacks> moveSet, HashMap<String, Double> stats, HashMap<Block, Integer> items,int level){
        this.name = name;
        this.moveSet = moveSet;
        this.stats = stats;
        this.items = items;
    }
    public Characters(Characters other){
        this.name = other.getName();
        this.moveSet = other.getMoveSet();
        this.stats = other.getStats();
        this.items = other.getItems();
    }
    //Primarily for Player class.
    public Characters(){        
        this.stats = new HashMap<String, Double>() {
            {
                put("Health", 100.0);
                put("Power", .75);
                put("Defense", .75);
                put("level",1.0);
                put("Experience",0.0);
            }
        };
        this.items = new HashMap<>();
        
        Attacks attack = new Attacks("Light Saber Slash", 10 * stats.get("Power"),.5);
        this.moveSet = new ArrayList<>();
        this.moveSet.add(attack);

    }
    public void addItem(Block item){
        if(items.containsKey(item)){
            items.put(item,items.get(item) +1);
        } else {
            items.put(item,1);
        }
    }
    public int getLevel() {
        return stats.get("level").intValue();
    }
    public void levelUp() {
        stats.put("level",stats.get("level") + 1);
        stats.put("Health",stats.get("Health") + 10);
        stats.put("Power",stats.get("Power") + .1);
        stats.put("Defense",stats.get("Defense") + .1);
    }

    public void gainExperience(double experience) {
        stats.put("Experience",stats.get("Experience") + experience);
        if(stats.get("Experience") >= 100) {
            levelUp();
            stats.put("Experience",stats.get("Experience") - 100);
        }
    }
    // This is used for the player in battle
    // public void addItem(String itemName){
    //     if(items.containsKey(itemName)){
    //         items.put(itemName,items.get(itemName) +1);
    //     } else {
    //         items.put(itemName,1);
    //     }
    // }
    public void useItem(Block item){
        if(items.containsKey(item) && items.get(item) > 0){
            getStats().put("Health",getStats().get("Health") + 30);
            items.put(item,items.get(item) -1);
        }
    }
    public void addAttack(Attacks attack){
        moveSet.add(attack);
    }

    public void takeDamage(double damage) {
        stats.put("Health",stats.get("Health")*stats.get("Defense") - damage);
    }

    public double calculateDamage(Attacks attack){
        //random number generator
        //if random number is greater than critProbability then the damage is greater.
        Random random = new Random();
        double number = random.nextDouble();
        if(number >= attack.getCritProbability()){
            return attack.getDamage() * 1.3;
        } else {
            return attack.getDamage();
        }
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public ArrayList<Attacks> getMoveSet() {
        return moveSet;
    }
    public int getSize(){
        return moveSet.size();
    }
    public HashMap<Block, Integer> getItems() {
        return items;
    }
    public HashMap<String, Double> getStats() {
        return stats;
    }
    //For computer controlled enemies, the decision of which attack to use will be handled by a min-max
    //algorithm then the attack will be executed by this method.
    public Attacks attack(Characters target, Attacks attack) {
        target.takeDamage(calculateDamage(attack));
        if(target instanceof EnemyCombatant enemy) {
            enemy.knownHumanMoves.add(attack);
        }
        return attack;
    }
    public boolean wonBattle(Characters target, Characters opponent) {
        return opponent.getStats().get("Health") <= 0;
    }
}