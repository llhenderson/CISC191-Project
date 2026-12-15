import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
public abstract class Characters {
    private String name;
    private ArrayList<Attacks> moveSet;
    private HashMap<String, Double> stats;
    private HashMap<Block, Integer> items;
    private ArrayList<Skill> skills;
    public int level;
    //Basic attack for all characters.
    public Characters(String name, ArrayList<Attacks> moveSet, HashMap<String, Double> stats, HashMap<Block, Integer> items,int level,ArrayList<Skill> skills){
        this.name = name;
        this.moveSet = moveSet;
        this.stats = stats;
        this.items = items;
        this.skills = skills;
    }
    public Characters(Characters other){
        this.name = other.getName();
        this.moveSet = other.getMoveSet();
        this.stats = new HashMap<>(other.getStats());
        this.items = other.getItems();
        this.skills = other.skills;
    }
    //For enemy creation
    public Characters(String name, ArrayList<Attacks>moveset, HashMap<String, Double> stats){
        this.name = name;
        this.moveSet = moveset;
        this.stats = stats;
    }
    //Primarily for Player class.
    public Characters(){        
        this.stats = new HashMap<String, Double>() {
            {   
                put("Max Health", 100.0);
                put("Health", 100.0);
                put("Power", .75);
                put("Defense", .75);
                put("level",1.0);
                put("Experience",0.0);
            }
        };
        this.level = 1;
        this.items = new HashMap<>();
        Attacks attack = new Attacks("Light Saber Slash",stats.get("Power"),.5);
        this.moveSet = new ArrayList<>();
        this.moveSet.add(attack);
        this.skills = new ArrayList<>();             

    }
    public ArrayList<Skill> getSkills(){
        return skills;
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
        stats.put("Max Health",stats.get("Max Health") + 10);
        stats.put("Power",stats.get("Power") + .1);
        stats.put("Defense",stats.get("Defense") + .1);
        
    }

    public boolean gainExperience(double experience) {
        stats.put("Experience",stats.get("Experience") + experience);
        int numLevels = stats.get("Experience").intValue() / 100;
        if(stats.get("Experience") >= 100) {
            for(int i =0; i < numLevels; i++){
            levelUp();
            }
            stats.put("Experience",stats.get("Experience") - 100);
            return true;
        }
        return false;
    }

    public void useItem(Block item){
        if(items.containsKey(item) && items.get(item) > 0){
            getStats().put("Health",getStats().get("Health") + 10);
            items.put(item,items.get(item) -1);
        }
    }
       public boolean useItem(HashMap<String,Integer> map, String key){
        if(map.containsKey(key) && map.get(key) > 0){
            
            if(getStats().get("Max Health") - getStats().get("Health") > 40){
                getStats().put("Health",getStats().get("Health") + 40);
            }else{
                getStats().put("Health",getStats().get("Max Health"));
            }
            map.put(key,map.get(key) -1);
            return true;
        }
        return false;
    }

    /** GETTERS*/
    public String getName() {
        return name;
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

    /** SETTERS */
    public void setName(String name) {
        this.name = name;
    }
    
    public void addAttack(Attacks attack){
        moveSet.add(attack);
    }
    public void addSkill(Skill skill){
        skills.add(skill);
    }

    /** ATTACK METHODS */

    //For computer controlled enemies, the decision of which attack to use will be handled by a min-max
    //algorithm then the attack will be executed by this method.
    public void takeDamage(double damage) {
        stats.put("Health",stats.get("Health")- damage);
    }
    
    public double calculateDamage(Attacks attack, double defense,double attackPower,double critProbability){
        //random number generator
        //if random number is greater than critProbability then the damage is greater.
        Random random = new Random();
        double number = random.nextDouble();
        if(number <= attack.getCritProbability()+critProbability){
            //Fix
            if(attack.getDamage()*1.3*attackPower -defense  > 0){
                return attack.getDamage()*1.3*attackPower -defense;
            }
            else {
                return 5;
            }
            
        } else {
            if(attack.getDamage()*attackPower -defense > 0){
                return attack.getDamage()*attackPower - defense;
            }
            else {
                return 5;
            }
        }
    }

    public Attacks attack(Characters target, Attacks attack, double battleDefense, double battleAttack,double critProb) {
        target.takeDamage(calculateDamage(attack,battleDefense,battleAttack,critProb));
        if(target instanceof EnemyCombatant enemy) {
            enemy.knownHumanMoves.add(attack);
        }
        return attack;
    }
    public boolean wonBattle(Characters target, Characters opponent) {
        return opponent.getStats().get("Health") <= 1;
    }
}