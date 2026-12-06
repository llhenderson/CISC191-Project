import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class EnemyCombatant extends Characters {
    List<Attacks> knownHumanMoves = new ArrayList<>();
    
    public EnemyCombatant() {
        super();
    }
    public EnemyCombatant(EnemyCombatant other){
        super(other);
    }
    public EnemyCombatant(String name, ArrayList<Attacks>moveset, HashMap<String, Double> stats, HashMap<Block, Integer> items,int level,ArrayList<Skill> skills){
        super(name,moveset,stats,items,level,skills);
    }

    public Double min_max_helper(Attacks attack, Player player, EnemyCombatant enemy, int activePlayer,int depth){
        // Initial maximizing - computer
        // Initial minimizing - human
        // Score to maximize is the computer health - human health
        Double max = Double.NEGATIVE_INFINITY;
        Double min = Double.POSITIVE_INFINITY;
        if(player.getStats().get("Health")<=0){
            return 1000.0;
        }
        if(enemy.getStats().get("Health")<=0){
            return -1000.0;
        }
        if(depth ==0){
            return enemy.getStats().get("Health") - player.getStats().get("Health");
        }
        
        //player is computer
        if(activePlayer ==1) {
            Player copyCharacter = new Player(player);
    
            enemy.attack(copyCharacter, attack, player.getStats().get("Defense").doubleValue(), enemy.getStats().get("Power").doubleValue(),0.0);
            if(knownHumanMoves.size() > 0 ){
            for(Attacks move : knownHumanMoves){
                Double eval = min_max_helper(move, copyCharacter, enemy, 0, depth-1);
                min = Math.min(min,eval);
                
            }
            return min;
            } else {
                return enemy.getStats().get("Health") - copyCharacter.getStats().get("Health");
            }
        }
        //player is human
        if(activePlayer ==0) {
            EnemyCombatant copyCharacter = new EnemyCombatant(enemy);
            player.attack(copyCharacter,attack,enemy.getStats().get("Defense").doubleValue(),enemy.getStats().get("Power").doubleValue(),0.0);
            for(Attacks computerMove : getMoveSet()){
                Double eval = min_max_helper(computerMove, player, copyCharacter, 1, depth-1);
                max = Math.max(max,eval);
            }
            return max;
        } else {
        return max;
        }
    }

    public Attacks choose_move(Player player, EnemyCombatant enemy){
        Attacks attack = enemy.getMoveSet().get(0);
        Double value = Double.NEGATIVE_INFINITY; 
        for(Attacks move : enemy.getMoveSet()){
            Double eval = min_max_helper(move,player,enemy,1,3);
            if(eval > value){
                attack = move;
                value = eval;
            }
        }
        return attack;
    }
    public double getExperience() {
        return level * 5;
    }
    
}