import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class EnemyCombatant extends Characters {
    List<Attacks> knownHumanMoves = new ArrayList<>();
    public EnemyCombatant() {
        super();
    }
    public EnemyCombatant(EnemyCombatant other){
        super();
    }
    public EnemyCombatant(String name, ArrayList<Attacks>moveset, HashMap<String, Double> stats) {
        super(name,moveset,stats);
    }

    public Double min_max_helper(Attacks attack, Player player, EnemyCombatant enemy, int activePlayer,int depth){
        // Initial maximizing - computer
        // Initial minimizing - human
        // Score to maximize is the computer health - human health
        Double max = 0.0;
        Double min = 200.0;
        if(depth ==0 || player.getStats().get("Health")==0){
            return Math.abs(player.getStats().get("Health") - enemy.getStats().get("Health"));
        }

        //player is computer
        if(activePlayer ==1) {
            Player copyCharacter = new Player(player);
            enemy.attack(copyCharacter,attack);
            for (Attacks knownHumanMove : knownHumanMoves) {
                //use a copy constructor for player
                
                Double eval = min_max_helper(knownHumanMove, copyCharacter, enemy, 0, depth-1);
                min = Math.min(min,eval);
            }
            return min;
        }
        //player is human
        if(activePlayer ==0) {
            EnemyCombatant copyCharacter = new EnemyCombatant(enemy);
            player.attack(copyCharacter,attack);
            for(Attacks computerMove : moveSet){
                Double eval = min_max_helper(computerMove, player, enemy, 1, depth-1);
                max = Math.max(max,eval);
            }
            return max;
        } else {
        return max;
        }
    }

    public Attacks choose_move(Player player, EnemyCombatant enemy){
        Attacks attack = enemy.getMoveSet().get(0);
        Double value = 0.0; 
        System.out.println(enemy.getMoveSet());
        for(Attacks move : enemy.getMoveSet()){
            System.out.println("move: " + move.getName());
            Double eval = min_max_helper(move,player,enemy,1,3);
            System.out.println("move value: " + eval);
            if(eval > value){
                attack = move;
                value = eval;
            }
        }
        return attack;
    }
    
}