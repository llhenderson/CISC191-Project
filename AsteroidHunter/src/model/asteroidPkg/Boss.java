import java.util.HashMap;
import java.util.ArrayList;

public class Boss extends EnemyCombatant {
    public Boss(String name, ArrayList<Attacks> moveset, HashMap<String, Double> stats) {
        super(name, moveset, stats);
    }
}