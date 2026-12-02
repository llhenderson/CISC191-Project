import java.util.HashMap;
import java.util.Random;
import java.util.ArrayList;
public abstract class Characters {
    private String name;
    public ArrayList<Attacks> moveSet;
    public HashMap<String, Double> stats;
    //Basic attack for all characters.
    public Characters(String name, ArrayList<Attacks> moveSet, HashMap<String, Double> stats) {
        this.name = name;
        this.moveSet = moveSet;
        this.stats = stats;

    }
    public Characters(Characters other){
        this.name = other.getName();
        this.moveSet = other.getMoveSet();
        this.stats = other.getStats();
    }
    //Primarily for Player class.
    public Characters(){        
        this.stats = new HashMap<String, Double>() {
            {
                put("Health", 100.0);
                put("Power", .75);
            }
        };
        Attacks attack = new Attacks("Light Saber Slash", 10 * stats.get("Power"),.5);
        this.moveSet = new ArrayList<Attacks>();
        this.moveSet.add(attack);

    }

    public void addAttack(Attacks attack){
        moveSet.add(attack);
    }
    public void takeDamage(double damage) {
        stats.put("Health",stats.get("Health") - damage);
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
    public ArrayList<Attacks> getMoveSet() {
        return moveSet;
    }
    public int getSize(){
        return moveSet.size();
    }
    public HashMap<String, Double> getStats() {
        return stats;
    }
    //For computer controlled enemies, the decision of which attack to use will be handled by a min-max
    //algorithm then the attack will be executed by this method.
    public void attack(Characters target, Attacks attack) {
        System.out.println(target+" is attacked with " + attack.getName());
        target.takeDamage(calculateDamage(attack));
        if(target instanceof EnemyCombatant enemy) {
            enemy.knownHumanMoves.add(attack);
        }
    }
}