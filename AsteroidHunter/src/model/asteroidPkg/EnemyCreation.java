import java.util.ArrayList;
import java.util.HashMap;
public class EnemyCreation {
    ArrayList<EnemyCombatant> listOfEnemies = new ArrayList<>();
    EnemyCreation(){
        ArrayList<Attacks> listOfAttacks = new AttacksCreation().getListOfAttacks();
        EnemyCombatant enemylevel1 = new EnemyCombatant("Varkesh", new ArrayList<Attacks>()
        {{
            add(listOfAttacks.get(0));
            add(listOfAttacks.get(3));
            add(listOfAttacks.get(9));
            add(listOfAttacks.get(13));
        }},new HashMap<String,Double>(){{
            put("Health", 65.0);
            put("Power", 0.75);
            put("Defense", 0.50);
            put("level",1.0);
            put("Experience", 100.0);
        }}
        );
        listOfEnemies.add(enemylevel1);

        EnemyCombatant enemylevel2 = new EnemyCombatant("Krazik", new ArrayList<Attacks>()
        {{
            add(listOfAttacks.get(0));
            add(listOfAttacks.get(3));
            add(listOfAttacks.get(9));
            add(listOfAttacks.get(13));
        }},new HashMap<String,Double>(){{
            put("Health", 75.0);
            put("Power", 0.85);
            put("Defense", 0.60);
            put("level",1.0);
            put("Experience",100.0);
        }}
        );
        listOfEnemies.add(enemylevel2);
    }
    public ArrayList<EnemyCombatant> getListOfEnemies(){
        return listOfEnemies;
    }
}